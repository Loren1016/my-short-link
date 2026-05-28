package com.wuguangyu.shortlink.admin.common.constant;

import org.springframework.stereotype.Component;

/**
 * 用户 redis缓存常量
 */
@Component
public class UserRedisCacheConstant {

    /**
     *  用户注册分布式锁
     */
    public static final String LOCK_USER_REGISTER_KEY = "short-link:lock:user-register";

    /**
     *  创建分组分布式锁
     */
    public static final String LOCK_GROUP_CREATE_KEY = "short-link:lock:group-create:%s";
}
