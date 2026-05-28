package com.wuguangyu.shortlink.project.dto.req;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuguangyu.shortlink.project.dao.entity.LinkAccessLogsDO;
import lombok.Data;

/**
 *  单个短链接指定时间段内访问记录监控请求参数
 */
@Data
public class ShortLinkStatsAccessRecordReqDTO extends Page<LinkAccessLogsDO> {

    /**
     *  完整短链接
     */
    private String fullShortUrl;

    /**
     *  分组标识
     */
    private String gid;

    /**
     *  开始日期
     */
    private String startDate;

    /**
     *  结束日期
     */
    private String endDate;

    /**
     *  启用标识 0：启用 1：未启用
     */
    private Integer enableStatus;
}
