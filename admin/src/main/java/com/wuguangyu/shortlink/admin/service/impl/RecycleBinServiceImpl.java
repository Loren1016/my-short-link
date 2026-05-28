package com.wuguangyu.shortlink.admin.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuguangyu.shortlink.admin.common.biz.user.UserContext;
import com.wuguangyu.shortlink.admin.common.convention.exception.ServiceException;
import com.wuguangyu.shortlink.admin.common.convention.result.Result;
import com.wuguangyu.shortlink.admin.dao.entity.GroupDO;
import com.wuguangyu.shortlink.admin.dao.mapper.GroupMapper;
import com.wuguangyu.shortlink.admin.remote.ShortLinkActualRemoteService;
import com.wuguangyu.shortlink.admin.remote.dto.req.ShortLinkRecycleBinPageReqDTO;
import com.wuguangyu.shortlink.admin.remote.dto.resp.ShortLinkPageRespDTO;
import com.wuguangyu.shortlink.admin.service.RecycleBinService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *  Url 回收站后管接口实现层
 */
@Service(value="adminRecycleBinServiceImpl")
@RequiredArgsConstructor
public class RecycleBinServiceImpl implements RecycleBinService {

    private final GroupMapper groupMapper;

    private final ShortLinkActualRemoteService shortLinkActualRemoteService;


    @Override
    public Result<Page<ShortLinkPageRespDTO>> pageRecycleBinShortLink(ShortLinkRecycleBinPageReqDTO requestParam) {
        LambdaQueryWrapper<GroupDO> queryWrapper = Wrappers.lambdaQuery(GroupDO.class)
                .eq(GroupDO::getUsername, UserContext.getUsername())
                .eq(GroupDO::getDelFlag, 0);
        List<GroupDO> groupDO = groupMapper.selectList(queryWrapper);
        if (CollUtil.isEmpty(groupDO)) {
            throw new ServiceException("用户未创建短链接分组");
        }
        requestParam.setGidList(groupDO.stream().map(GroupDO::getGid).toList());
        return shortLinkActualRemoteService.pageRecycleBinShortLink(requestParam.getGidList(),
                requestParam.getCurrent(), requestParam.getSize());
    }
}
