package com.wuguangyu.shortlink.admin.controller;


import com.wuguangyu.shortlink.admin.common.convention.result.Result;
import com.wuguangyu.shortlink.admin.remote.ShortLinkActualRemoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * url 标题控制层
 */
@RestController(value="adminUrlTitleController")
@RequiredArgsConstructor
public class UrlTitleController {

    private final ShortLinkActualRemoteService shortLinkActualRemoteService;

    /**
     * 根据url获取标题
     */
    @GetMapping("/api/short-link/admin/v1/title")
    public Result<String> getTitleByUrl(@RequestParam("url") String url) throws IOException {
        return shortLinkActualRemoteService.getTitleByUrl(url);
    }
}
