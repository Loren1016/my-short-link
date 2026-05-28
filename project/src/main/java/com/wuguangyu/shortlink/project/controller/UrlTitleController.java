package com.wuguangyu.shortlink.project.controller;

import com.wuguangyu.shortlink.project.common.convention.result.Result;
import com.wuguangyu.shortlink.project.common.convention.result.Results;
import com.wuguangyu.shortlink.project.service.UrlTitleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * url 标题控制层
 */
@RestController
@RequiredArgsConstructor
public class UrlTitleController {

    private final UrlTitleService urlTitleService;

    /**
     * 根据url获取标题
     */
    @GetMapping("/api/short-link/v1/title")
    public Result<String> getTitleByUrl(@RequestParam("url") String url) throws IOException {
        return Results.success(urlTitleService.getTitleByUrl(url));
    }
}
