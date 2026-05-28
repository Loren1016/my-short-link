package com.wuguangyu.shortlink.admin.toolkit;

import java.security.SecureRandom;

/**
 * 分组ID随机生成器
 */
public final class RandomUtil {

    // 定义包含大写字母、小写字母和数字的字符池
    private static final String CHAR_POOL = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    /**
     * 生成指定长度的随机字母数字组合
     * * @param length 生成多少位
     * @return 随机字符串
     */
    public static String generateRandomCode(int length) {
        if (length <= 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            // 从池中随机抓取一个索引
            int index = RANDOM.nextInt(CHAR_POOL.length());
            sb.append(CHAR_POOL.charAt(index));
        }
        return sb.toString();
    }

    /**
     * 生成随机分组id
     * @return
     */
    public static String generateRandomCode() {
        return generateRandomCode(6);
    }
}
