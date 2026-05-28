package com.wuguangyu.shortlink.admin.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wuguangyu.shortlink.admin.common.convention.exception.ClientException;
import com.wuguangyu.shortlink.admin.common.enums.UserErrorCodeEnum;
import com.wuguangyu.shortlink.admin.dao.entity.UserDO;
import com.wuguangyu.shortlink.admin.dao.mapper.UserMapper;
import com.wuguangyu.shortlink.admin.dto.req.UserLoginReqDTO;
import com.wuguangyu.shortlink.admin.dto.req.UserRegisterReqDTO;
import com.wuguangyu.shortlink.admin.dto.req.UserUpdateReqDTO;
import com.wuguangyu.shortlink.admin.dto.resp.UserLoginRespDTO;
import com.wuguangyu.shortlink.admin.dto.resp.UserRespDTO;
import com.wuguangyu.shortlink.admin.service.GroupService;
import com.wuguangyu.shortlink.admin.service.UserService;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RBloomFilter;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.BeanUtils;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static com.wuguangyu.shortlink.admin.common.constant.UserRedisCacheConstant.LOCK_USER_REGISTER_KEY;
import static com.wuguangyu.shortlink.admin.common.enums.UserErrorCodeEnum.*;

/**
 * 用户接口实现层
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, UserDO> implements UserService {
    private final RBloomFilter<String> userRegisterCachePenetrationBloomFilter;
    private final RedissonClient redissonClient;
    private final StringRedisTemplate stringRedisTemplate;
    private final GroupService groupService;

    @Override
    public UserRespDTO getUserByUsername(String username) {
        UserDO userDO = this.query().eq("username", username).one();
        if (userDO == null) {
            throw new ClientException(UserErrorCodeEnum.USER_NULL);
        }
        UserRespDTO result =  new UserRespDTO();
        BeanUtils.copyProperties(userDO, result);
        return result;
    }

    @Override
    public Boolean hasUsername(String username) {
        return userRegisterCachePenetrationBloomFilter.contains(username);
    }

    @Override
    public void register(UserRegisterReqDTO requestParam) {
        if (hasUsername(requestParam.getUsername())) {
            throw new ClientException(USER_NAME_EXIST);
        }
        RLock lock = redissonClient.getLock(LOCK_USER_REGISTER_KEY);
        try {
            if (lock.tryLock()) {
                try {
                    int insert = baseMapper.insert(BeanUtil.toBean(requestParam, UserDO.class));
                    if (insert < 1) {
                        throw new ClientException(USER_EXIST);
                    }
                } catch (DuplicateKeyException ex) {
                    throw new ClientException(USER_NAME_EXIST);
                }
                userRegisterCachePenetrationBloomFilter.add(requestParam.getUsername());
                groupService.saveGroup(requestParam.getUsername(),"默认分组");
                return;
            }
            throw new ClientException(USER_NAME_EXIST);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void update(UserUpdateReqDTO requestParam) {
        LambdaUpdateWrapper<UserDO> wrapper = Wrappers.lambdaUpdate(UserDO.class)
                .eq(UserDO::getUsername, requestParam.getUsername());
        baseMapper.update(BeanUtil.toBean(requestParam, UserDO.class),wrapper);
    }

    @Override
    public UserLoginRespDTO login(UserLoginReqDTO requestParam) {
        LambdaQueryWrapper<UserDO> loginQuery = Wrappers.lambdaQuery(UserDO.class)
                .eq(UserDO::getUsername, requestParam.getUsername())
                .eq(UserDO::getPassword, requestParam.getPassword());
        UserDO userDO = baseMapper.selectOne(loginQuery);
        if (userDO == null) {
            throw new ClientException("用户不存在");
        }
        String key = "login_" + requestParam.getUsername();
        Map<Object, Object> hasLoginMap = stringRedisTemplate.opsForHash().entries(key);
        if (CollUtil.isNotEmpty(hasLoginMap)) {
            stringRedisTemplate.expire(key, 30L, TimeUnit.MINUTES);
            String token = hasLoginMap.keySet().stream().findFirst().map(Objects::toString).orElseThrow(()->new ClientException("用户登录错误"));
            return new UserLoginRespDTO(token);
        }
        String token = UUID.randomUUID().toString();
        stringRedisTemplate.opsForHash().put(key, token, JSONUtil.toJsonStr(userDO));
        stringRedisTemplate.expire(key, 30L, TimeUnit.MINUTES);
        return new UserLoginRespDTO(token);
    }

    @Override
    public Boolean checkLogin(String username, String token) {
        return stringRedisTemplate.opsForHash().get("login_"+username, token) != null;
    }

    @Override
    public void logout(String token, String username) {
        if (checkLogin(username, token)) {
            stringRedisTemplate.delete("login_"+username);
            return;
        }
        throw new ClientException("用户Token不存在或用户未登录");
    }
}
