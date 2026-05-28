package com.wuguangyu.shortlink.project.mq.idemponent;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 *  消息队列幂等类
 */
@Component
@RequiredArgsConstructor
public class MessageQueueIdempotentHandler {

    private final StringRedisTemplate stringRedisTemplate;

    private static final String MESSAGE_QUEUE_PREFIX = "short-link:idempotent:";


    /**
     *  判断消息队列消息是否消费过
     *
     * @param messageId 消息唯一标识
     * @return 消息是否消费过
     */
    public boolean isMessageProcessed(String messageId) {
        String key = MESSAGE_QUEUE_PREFIX + messageId;
        return Boolean.TRUE.equals(stringRedisTemplate.opsForValue().setIfAbsent(key, "0", 2, TimeUnit.MINUTES));
    }

    /**
     * 判断消息是否消费完成
     *
     * @param messageId 消息唯一标识
     * @return 消息是否消费完成
     */
    public boolean isAccomplished(String messageId) {
        String key = MESSAGE_QUEUE_PREFIX + messageId;
        return Objects.equals(stringRedisTemplate.opsForValue().get(key), "1");
    }

    /**
     *  将消息设置为完成
     *
     * @param messageId 消息唯一标识
     */
    public void setAccomplished(String messageId) {
        String key = MESSAGE_QUEUE_PREFIX + messageId;
        stringRedisTemplate.opsForValue().set(key, "1", 2, TimeUnit.MINUTES);
    }

    /**
     *  消息消费发生错误时删除消费标识
     *
     * @param messageId 消息唯一ID
     */
    public void delMessageProcessed(String messageId) {
        String key = MESSAGE_QUEUE_PREFIX + messageId;
        stringRedisTemplate.delete(key);
    }


}
