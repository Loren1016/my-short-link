package com.wuguangyu.shortlink.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wuguangyu.shortlink.admin.dao.entity.GroupDO;
import com.wuguangyu.shortlink.admin.dto.req.ShortLinkGroupSortReqDTO;
import com.wuguangyu.shortlink.admin.dto.req.ShortLinkGroupUpdateReqDTO;
import com.wuguangyu.shortlink.admin.dto.resp.ShortLinkGroupRespDTO;

import java.util.List;

/**
 * 短链接分组接口层
 */
public interface GroupService extends IService<GroupDO> {

    /**
     * 新增短链接分组
     * @param groupName 短链接分组名称
     */
    void saveGroup(String groupName);

    /**
     * 新增短链接分组
     * @param username 用户名
     * @param groupName 短链接分组名称
     */
    void saveGroup(String username, String groupName);

    /**
     * 查询用户短链接分组集合
     * @return
     */
    List<ShortLinkGroupRespDTO> listGroup();

    /**
     * 修改短链接分组信息
     * @param requestParam 短链接分组信息修改请求参数
     */
    void updateGroup(ShortLinkGroupUpdateReqDTO requestParam);

    /**
     * 删除短链接分组（软删除）
     * @param gid
     */
    void delete(String gid);

    /**
     *  短链接分组排序
     * @param requestParam 短链接分组排序请求参数
     */
    void sort(List<ShortLinkGroupSortReqDTO> requestParam);
}
