package com.wuguangyu.shortlink.project.common.convention.result;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 全局返回对象
 */
@Data
// 链式调用支持
// 三个属性： chain 是否启用链式调用  fluent 是否使用流畅风格（去掉set/get前缀)  prefix  字段前缀，生成方法时会去掉这些前缀x
@Accessors(chain = true)
// implements Serializable 支持对象的序列化和反序列化，
public class Result<T> implements Serializable {

    // 序列化id，保证类的序列化和反序列化的结果一致
    @Serial
    private static final long serialVersionUID = 5679018624309023727L;

    /**
     * 正确返回码
     */
    public static final String SUCCESS_CODE = "0";

    /**
     * 返回码
     */
    private String code;

    /**
     * 返回消息
     */
    private String message;

    /**
     * 响应数据
     */
    private T data;

    /**
     * 请求ID
     */
    private String requestId;

    // isxx方法，会自动返回xx属性，值则为该方法的返回值
    public boolean isSuccess() {
        return SUCCESS_CODE.equals(code);
    }
}