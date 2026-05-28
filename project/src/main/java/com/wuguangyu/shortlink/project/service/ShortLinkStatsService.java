package com.wuguangyu.shortlink.project.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkGroupStatsReqDTO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkStatsGroupAccessRecordReqDTO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkStatsAccessRecordReqDTO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkStatsReqDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkGroupStatsRespDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkStatsGroupAccessRecordRespDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkStatsAccessRecordRespDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkStatsRespDTO;

/**
 *  短链接监控接口层
 */
public interface ShortLinkStatsService {

    /**
     * 获取单个短链接监控数据
     *
     * @param requestParam 获取短链接监控数据入参
     * @return 短链接监控数据
     */
    ShortLinkStatsRespDTO oneShortLinkStats(ShortLinkStatsReqDTO requestParam);

    /**
     * 单个短链接指定时间段内访问记录监控
     *
     * @param requestParam 单个短链接访问记录监控入参
     * @return 短链接访问记录监控数据
     */
    IPage<ShortLinkStatsAccessRecordRespDTO> oneShortLinkStatsAccessRecord(ShortLinkStatsAccessRecordReqDTO requestParam);

    /**
     * 分组短链接指定时间段内访问记录监控
     *
     * @param requestParam 分组短链接访问记录监控入参
     * @return 分组短链接访问记录监控数据
     */
    IPage<ShortLinkStatsGroupAccessRecordRespDTO> groupShortLinkStatsAccessRecord(ShortLinkStatsGroupAccessRecordReqDTO requestParam);

    /**
     * 获取分组短链接监控数据
     *
     * @param requestParam 获取分组短链接监控数据入参
     * @return 分组短链接监控数据
     */
    ShortLinkGroupStatsRespDTO groupShortLinkStats(ShortLinkGroupStatsReqDTO requestParam);
}
