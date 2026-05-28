package com.wuguangyu.shortlink.admin.dto.req;

import lombok.Data;

/**
 * 短链接分组排序请求参数
 */
@Data
public class ShortLinkGroupSortReqDTO {
    /**
     * 分组排序
     */
    private Integer sortOrder;

    /**
     * 分组gid
     */
    private String gid;
}
