package com.example.sentinel.config;

import jdk.jfr.DataAmount;
import lombok.data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
@ConfigurationProperties(prefix = "rate-limit")
@Data
public class RateLimitProperties {
    private Map<String, Plan> plans;

    @Data
    public static class Plan{
        private int capacity;
        private int refillRate;
        private int refillIntervalSeconds;
    }
}
