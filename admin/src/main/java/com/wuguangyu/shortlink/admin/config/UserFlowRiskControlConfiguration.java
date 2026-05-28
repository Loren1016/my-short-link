package com.wuguangyu.shortlink.admin.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

/**
 *  用户流量风控配置类
 */
@Data
@Component
@Configuration
@ConfigurationProperties(prefix="short-link.flow-limit")
public class UserFlowRiskControlConfiguration {

    /**
     * 是否开启用户流量风控验证
     */
    private Boolean enable;

    /**
     * 用户流量风控时间窗口
     */
    private String timeWindow;

    /**
     * 用户流量风控阈值
     */
    private Long maxAccessCount;

}
