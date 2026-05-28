package com.wuguangyu.shortlink.admin.dto.req;

import lombok.Data;

@Data
public class ShortLinkGroupUpdateReqDTO {
    /**
     * 短链接分组名称
     */
    private String name;

    /**
     * 分组标识
     */
    private String gid;
}
