package com.laboratory.application.security.config;

import com.laboratory.application.security.properties.JwtProperties;
import com.laboratory.application.security.util.JwtUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Jwt 配置
 */
@Configuration
public class JwtConfig {

    /**
     * Jwt 工具类
     *
     * @param jwtProperties
     * @return
     */
    @Bean
    public JwtUtil jwtUtil(JwtProperties jwtProperties) {
        return new JwtUtil(
                jwtProperties.getSecret(),
                jwtProperties.getIssuer(),
                jwtProperties.getExpireMinutes()
        );
    }

}
