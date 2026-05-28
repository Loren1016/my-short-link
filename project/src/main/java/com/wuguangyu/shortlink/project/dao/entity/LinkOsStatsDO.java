package com.wuguangyu.shortlink.project.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.wuguangyu.shortlink.project.common.database.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 *  短链接操作系统访问统计实体
 */
@Data
@TableName("t_link_os_stats")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LinkOsStatsDO extends BaseDO {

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
     *  操作系统
     */
    private String os;
}
