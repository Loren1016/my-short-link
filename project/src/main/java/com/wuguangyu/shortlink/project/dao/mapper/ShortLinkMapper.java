package com.wuguangyu.shortlink.project.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.wuguangyu.shortlink.project.dao.entity.ShortLinkDO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkPageReqDTO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 短链接持久层
 */
public interface ShortLinkMapper extends BaseMapper<ShortLinkDO> {

    /**
     *  短链接汇总统计更新
     *
     * @param gid 分组标识
     * @param fullShortUrl 完整短链接
     * @param totalPV 总PV
     * @param totalUV 总UV
     * @param totalUIP 总UIP
     */
    @Update("update t_link set total_pv = total_pv+#{totalPV}, total_uv = total_uv+#{totalUV}, total_uip = total_uip+#{totalUIP} where gid = #{gid} and full_short_url = #{fullShortUrl}")
    void incrementStats(@Param("gid") String gid,
                        @Param("fullShortUrl") String fullShortUrl,
                        @Param("totalPV") Integer totalPV,
                        @Param("totalUV") Integer totalUV,
                        @Param("totalUIP") Integer totalUIP);

    /**
     * 分页统计短链接
     */
    IPage<ShortLinkDO> pageLink(ShortLinkPageReqDTO requestParam);
}
