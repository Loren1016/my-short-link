package com.wuguangyu.shortlink.admin.remote.dto.req;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

/**
 *  单个短链接指定时间段内访问记录监控请求参数
 */
@Data
public class ShortLinkStatsGroupAccessRecordReqDTO extends Page {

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

}