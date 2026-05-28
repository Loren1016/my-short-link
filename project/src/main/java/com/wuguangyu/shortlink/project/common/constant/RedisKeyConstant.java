package com.wuguangyu.shortlink.project.common.constant;

public class RedisKeyConstant {

    /**
     * 短链接跳转Key
     */
    public static final String  SHORT_LINK_GOTO_KEY = "short-link_goto_%s";

    /**
     * 短链接跳转是否为空Key
     */
    public static final String SHORT_LINK_IS_NULL_GOTO_KEY = "short-link_is-null_goto_%s";

    /**
     * 短链接跳转锁Key
     */
    public static final String  SHORT_LINK_LOCK_GOTO_KEY = "short-link_lock_goto_%s";

    /**
     * 短链接修改分组 ID 锁前缀 Key
     */
    public static final String LOCK_GID_UPDATE_KEY = "short-link_lock_update-gid_%s";

    /**
     * 短链接延迟队列消费统计 Key
     */
    public static final String DELAY_QUEUE_STATS_KEY = "short-link_delay-queue:stats";
}
