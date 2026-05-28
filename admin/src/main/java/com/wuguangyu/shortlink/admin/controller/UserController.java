package com.wuguangyu.shortlink.admin.controller;

import cn.hutool.core.bean.BeanUtil;
import com.wuguangyu.shortlink.admin.common.convention.result.Result;
import com.wuguangyu.shortlink.admin.common.convention.result.Results;
import com.wuguangyu.shortlink.admin.dto.req.UserLoginReqDTO;
import com.wuguangyu.shortlink.admin.dto.req.UserRegisterReqDTO;
import com.wuguangyu.shortlink.admin.dto.req.UserUpdateReqDTO;
import com.wuguangyu.shortlink.admin.dto.resp.UserActualRespDTO;
import com.wuguangyu.shortlink.admin.dto.resp.UserLoginRespDTO;
import com.wuguangyu.shortlink.admin.dto.resp.UserRespDTO;
import com.wuguangyu.shortlink.admin.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理控制层
 */
@RestController
//构造器注入 TODO 查一下为什么要用构造器注入
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    /**
     * 根据用户名查询用户脱敏信息
     */
    @GetMapping("/api/short-link/admin/v1/user/{username}")
    public Result<UserRespDTO> getUserByUsername(@PathVariable(value = "username") String username) {
        UserRespDTO result = userService.getUserByUsername(username);
        return Results.success(result);
    }

    /**
     * 根据用户名查询用户无脱敏信息
     */
    @GetMapping("/api/short-link/admin/v1/actual/user/{username}")
    public Result<UserActualRespDTO> getActualUserByUsername(@PathVariable(value = "username") String username) {
        return Results.success(BeanUtil.toBean(userService.getUserByUsername(username), UserActualRespDTO.class));
    }

    /**
     * 校验用户名是否已经存在
     */
    @GetMapping("/api/short-link/admin/v1/user/has-username")
    public Result<Boolean> hasUsername(@RequestParam(value = "username") String username) {
        return Results.success(userService.hasUsername(username));
    }

    /**
     * 用户注册
     */
    @PostMapping("/api/short-link/admin/v1/user")
    public Result<Void> register(@RequestBody UserRegisterReqDTO requestParam) {
        userService.register(requestParam);
        return Results.success();
    }

    /**
     * 修改用户
     */
    @PutMapping("/api/short-link/admin/v1/user")
    public Result<Void> update(@RequestBody UserUpdateReqDTO requestParam) {
        userService.update(requestParam);
        return Results.success();
    }

    /**
     * 用户登录
     */
    @PostMapping("/api/short-link/admin/v1/user/login")
    public Result<UserLoginRespDTO> login(@RequestBody UserLoginReqDTO requestParam) {
        return Results.success(userService.login(requestParam));
    }

    /**
     * 检验用户是否登录
     */
    @GetMapping("/api/short-link/admin/v1/user/check-login")
    public Result<Boolean> checkLogin(@RequestParam(value="username") String username,@RequestParam(value="token") String token) {
        return Results.success(userService.checkLogin(username, token));
    }

    /**
     * 用户退出登录
     */
    @DeleteMapping("/api/short-link/admin/v1/user/logout")
    public Result<Void> logout(@RequestParam(value="username") String username,@RequestParam(value="token") String token) {
        userService.logout(token,username);
        return Results.success();
    }
}
