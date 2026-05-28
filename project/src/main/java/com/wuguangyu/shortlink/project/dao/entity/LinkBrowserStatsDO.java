package com.wuguangyu.shortlink.project.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.wuguangyu.shortlink.project.common.database.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 *  短链接浏览器访问统计实体
 */
@Data
@TableName("t_link_browser_stats")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LinkBrowserStatsDO extends BaseDO {
    /**
     * 完整短链接
     */
    private String fullShortUrl;

    /**
     *  分组标识
     */
    private String gid;

    /**
     *  日期
     */
    private Date date;

    /**
     *  数量
     */
    private Integer cnt;

    /**
     *  浏览器
     */
    private String browser;

}
