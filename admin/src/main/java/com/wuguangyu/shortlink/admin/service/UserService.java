package com.wuguangyu.shortlink.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wuguangyu.shortlink.admin.dao.entity.UserDO;
import com.wuguangyu.shortlink.admin.dto.req.UserLoginReqDTO;
import com.wuguangyu.shortlink.admin.dto.req.UserRegisterReqDTO;
import com.wuguangyu.shortlink.admin.dto.req.UserUpdateReqDTO;
import com.wuguangyu.shortlink.admin.dto.resp.UserLoginRespDTO;
import com.wuguangyu.shortlink.admin.dto.resp.UserRespDTO;

/**
 * 用户接口层
 */
public interface UserService extends IService<UserDO> {

    /**
     * 根据用户名插叙你用户信息
     * @param username 用户名
     * @return 用户返回实体
     */
    UserRespDTO getUserByUsername(String username);

    /**
     * 检查用户名是否已存在
     * @param username 用户名
     * @return 已存在返回 True, 不存在则返回False
     */
    Boolean hasUsername(String username);

    /**
     * 用户注册
     * @param requestParam 用户注册请求参数
     */
    void register(UserRegisterReqDTO requestParam);

    /**
     * 修改用户
     * @param requestParam 修改用户请求参数
     */
    void update(UserUpdateReqDTO requestParam);

    /**
     * 用户登录
     * @param requestParam 用户登录请求参数
     * @return 用户登录返回响应
     */
    UserLoginRespDTO login(UserLoginReqDTO requestParam);

    /**
     * 检验用户是否登录
     * @param token 用户token
     * @param username 用户名
     * @return 是否登录标识 True 已登录 ， False 未登录
     */
    Boolean checkLogin(String username, String token);

    /**
     * 用户退出登录
     * @param token 用户token
     * @param username 用户名
     */
    void logout(String token, String username);
}
