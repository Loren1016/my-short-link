package com.wuguangyu.shortlink.project.dto.req;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuguangyu.shortlink.project.dao.entity.LinkAccessLogsDO;
import lombok.Data;

/**
 *  单个短链接指定时间段内访问记录监控请求参数
 */
@Data
public class ShortLinkStatsGroupAccessRecordReqDTO extends Page<LinkAccessLogsDO> {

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