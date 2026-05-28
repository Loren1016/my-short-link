package com.wuguangyu.shortlink.project.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wuguangyu.shortlink.project.dao.entity.LinkStatsTodayDO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;

/**
 *  短链接今日访问数据监控持久层
 */
public interface LinkStatsTodayMapper extends BaseMapper<LinkStatsTodayDO> {

    /**
     *  短链接监控今日访问数据统计
     * @param linkStatsToday 今日访问数据入参
     */
    @Insert("insert into t_link_stats_today (full_short_url, gid, date, today_pv, today_uv, today_uip, create_time, update_time,del_flag)" +
            " values (#{linkStatsToday.fullShortUrl}, #{linkStatsToday.gid}, #{linkStatsToday.date}, #{linkStatsToday.todayPv}, #{linkStatsToday.todayUv}, #{linkStatsToday.todayUip}, now(), now(), 0)" +
            " on duplicate key update today_pv = today_pv + #{linkStatsToday.todayPv}, today_uv = today_uv + #{linkStatsToday.todayUv}, today_uip = today_uip + #{linkStatsToday.todayUip}")
    void shortLinkStatsToday(@Param("linkStatsToday") LinkStatsTodayDO linkStatsToday);
}
