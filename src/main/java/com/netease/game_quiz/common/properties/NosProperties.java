package com.netease.game_quiz.common.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "game.nos")
@Data
public class NosProperties {
    private String accessKey;
    private String secretKey;
    private String bucket;
    private String privateBucket;
}
