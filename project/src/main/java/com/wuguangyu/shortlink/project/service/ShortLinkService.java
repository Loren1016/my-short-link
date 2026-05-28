package com.wuguangyu.shortlink.project.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wuguangyu.shortlink.project.dao.entity.ShortLinkDO;
import com.wuguangyu.shortlink.project.dto.biz.ShortLinkStatsRecordDTO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkBatchCreateReqDTO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkCreateReqDTO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkPageReqDTO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkUpdateReqDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkBatchCreateRespDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkCountRespDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkCreateRespDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkPageRespDTO;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * 短链接接口层
 */
public interface ShortLinkService extends IService<ShortLinkDO> {

    /**
     * 创建短链接
     *
     * @param requestParam 创建短链接请求参数
     * @return 短链接创建信息
     */
    ShortLinkCreateRespDTO createShortLink(ShortLinkCreateReqDTO requestParam);

    /**
     * 批量创建短链接
     *
     * @param requestParam 批量创建短链接请求参数
     * @return 批量创建短链接返回参数
     */
    ShortLinkBatchCreateRespDTO batchCreateShortLink(ShortLinkBatchCreateReqDTO requestParam);

    /**
     * 修改短链接
     *
     * @param requestParam 短链接修改请求参数
     */
    void updateShortLink(ShortLinkUpdateReqDTO requestParam);

    /**
     *  短链接分页查询
     *
     * @param requestParam 短链接分页查询请求参数
     * @return 短链接分页查询返回响应
     */
    IPage<ShortLinkPageRespDTO> pageShortLink(ShortLinkPageReqDTO requestParam);

    /**
     *  插叙分组下短链接数量
     *
     * @param requestParam 分组标识列表
     * @return 分组下短链接数量响应
     */
    List<ShortLinkCountRespDTO> groupCount(List<String> requestParam);

    /**
     * 重定向
     * @param shortUri 短链接uri
     * @param request Http 请求
     * @param response Http 响应
     */
    void restore(String shortUri, ServletRequest request, ServletResponse response) throws IOException;

    /**
     * 短链接统计
     *
     * @param fullShortUrl         完整短链接
     * @param gid                  分组标识
     * @param shortLinkStatsRecord 短链接统计实体参数
     */
    void shortLinkStats(String fullShortUrl, String gid, ShortLinkStatsRecordDTO shortLinkStatsRecord);

}
