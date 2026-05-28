package com.wuguangyu.shortlink.admin.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuguangyu.shortlink.admin.common.convention.result.Result;
import com.wuguangyu.shortlink.admin.remote.dto.req.ShortLinkRecycleBinPageReqDTO;
import com.wuguangyu.shortlink.admin.remote.dto.resp.ShortLinkPageRespDTO;

/**
 *  Url 回收站后管接口层
 */
public interface RecycleBinService {

    /**
     * 回收站短链接分页查询
     * @param requestParam 分页查询请求参数
     * @return 分页查询返回响应包装
     */
    Result<Page<ShortLinkPageRespDTO>> pageRecycleBinShortLink(ShortLinkRecycleBinPageReqDTO requestParam);
}
