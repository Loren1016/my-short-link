package com.wuguangyu.shortlink.admin.controller;

import com.wuguangyu.shortlink.admin.common.convention.result.Result;
import com.wuguangyu.shortlink.admin.common.convention.result.Results;
import com.wuguangyu.shortlink.admin.dto.req.ShortLinkGroupSaveReqDTO;
import com.wuguangyu.shortlink.admin.dto.req.ShortLinkGroupSortReqDTO;
import com.wuguangyu.shortlink.admin.dto.req.ShortLinkGroupUpdateReqDTO;
import com.wuguangyu.shortlink.admin.dto.resp.ShortLinkGroupRespDTO;
import com.wuguangyu.shortlink.admin.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 短链接分组控制层
 */
@RestController
@RequiredArgsConstructor
public class GroupController {
    private final GroupService groupService;

    /**
     * 新增短链接分组
     */
    @PostMapping("/api/short-link/admin/v1/group")
    public Result<Void> save(@RequestBody ShortLinkGroupSaveReqDTO requestParam) {
        groupService.saveGroup(requestParam.getName());
        return Results.success();
    }

    /**
     * 查询寻短链接分组
     */
    @GetMapping("/api/short-link/admin/v1/group")
    public Result<List<ShortLinkGroupRespDTO>> listGroup() {
        return Results.success(groupService.listGroup());
    }

    /**
     * 修改短链接分组名
     */
    @PutMapping("/api/short-link/admin/v1/group")
    public Result<Void> update(@RequestBody ShortLinkGroupUpdateReqDTO requestParam) {
        groupService.updateGroup(requestParam);
        return Results.success();
    }

    /**
     * 删除短链接分组（软删除）
     */
    @DeleteMapping("/api/short-link/admin/v1/group")
    public Result<Void> delete(@RequestParam String gid) {
        groupService.delete(gid);
        return Results.success();
    }

    /**
     * 短链接分组排序
     */
    @PostMapping("/api/short-link/admin/v1/group/sort")
    public Result<Void> sort(@RequestBody List<ShortLinkGroupSortReqDTO> requestParam) {
        groupService.sort(requestParam);
        return Results.success();
    }

}
