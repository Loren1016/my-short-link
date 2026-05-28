package com.wuguangyu.shortlink.admin.dto.resp;

import lombok.Data;

/**
 * 分组下短链接数量响应
 */
@Data
public class ShortLinkGroupCountQueryRespDTO {
    /**
     * 分组标识
     */
    private String gid;

    /**
     * 分组下短链接数量
     */
    private Integer shortLinkCount;
}
