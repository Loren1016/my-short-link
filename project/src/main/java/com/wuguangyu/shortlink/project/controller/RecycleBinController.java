package com.wuguangyu.shortlink.project.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.wuguangyu.shortlink.project.common.convention.result.Result;
import com.wuguangyu.shortlink.project.common.convention.result.Results;
import com.wuguangyu.shortlink.project.dto.req.RecycleBinRecoverReqDTO;
import com.wuguangyu.shortlink.project.dto.req.RecycleBinRemoveReqDTO;
import com.wuguangyu.shortlink.project.dto.req.RecycleBinSaveReqDTO;
import com.wuguangyu.shortlink.project.dto.req.ShortLinkRecycleBinPageReqDTO;
import com.wuguangyu.shortlink.project.dto.resp.ShortLinkPageRespDTO;
import com.wuguangyu.shortlink.project.service.RecycleBinService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RecycleBinController {

    private final RecycleBinService recycleBinService;

    /**
     * 短链接移至回收站
     */
    @PostMapping("/api/short-link/v1/recycle-bin/save")
    public Result<Void> saveRecycleBin(@RequestBody RecycleBinSaveReqDTO requestParam) {
        recycleBinService.save(requestParam);
        return Results.success();
    }

    /**
     * 分页查询回收站短链接
     */
    @GetMapping("/api/short-link/v1/recycle-bin/page")
    public Result<IPage<ShortLinkPageRespDTO>> pageRecycleBinShortLink(ShortLinkRecycleBinPageReqDTO requestParam) {
        return Results.success(recycleBinService.pageRecycleBinShortLink(requestParam));
    }

    /**
     *  恢复回收站内短链接
     */
    @PostMapping("/api/short-link/v1/recycle-bin/recover")
    public Result<Void> recoverRecycleBin(@RequestBody RecycleBinRecoverReqDTO requestParam) {
        recycleBinService.recoverRecycleBin(requestParam);
        return Results.success();
    }

    @PostMapping("/api/short-link/v1/recycle-bin/remove")
    public Result<Void> removeRecycleBin(@RequestBody RecycleBinRemoveReqDTO requestParam) {
        recycleBinService.removeRecycleBin(requestParam);
        return Results.success();
    }
}
