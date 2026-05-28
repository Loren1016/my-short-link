package com.wuguangyu.shortlink.project.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wuguangyu.shortlink.project.dao.entity.ShortLinkDO;
import com.wuguangyu.shortlink.project.dto.req.RecycleBinRecoverReqDTO;
import com.wuguangyu.shortlink.project.dto.req.RecycleBinRemoveReqDTO;
import com.wuguangyu.shortlink.project.dto.req.RecycleBinSaveReqDTO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkRecycleBinPageReqDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkPageRespDTO;

public interface RecycleBinService extends IService<ShortLinkDO> {

    /**
     * 保存回收站
     *
     * @param requestParam 保存回收站请求参数
     */
    void save(RecycleBinSaveReqDTO requestParam);

    /**
     *  回收站短链接分页查询
     *
     * @param requestParam 短链接分页查询请求参数
     * @return 短链接分页查询返回响应
     */
    IPage<ShortLinkPageRespDTO> pageRecycleBinShortLink(ShortLinkRecycleBinPageReqDTO requestParam);

    /**
     *  恢复回收站内的短链接
     *
     * @param requestParam 恢复短链接请求参数
     */
    void recoverRecycleBin(RecycleBinRecoverReqDTO requestParam);

    /**
     *  删除回收站内短链接
     *
     * @param requestParam 回收站删除短链接请求参数
     */
    void removeRecycleBin(RecycleBinRemoveReqDTO requestParam);
}
