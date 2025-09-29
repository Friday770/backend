package com.laboratory.infrastructure.minio.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Minio 配置属性
 */
@Data
@Component
@ConfigurationProperties(prefix = "minio")
public class MinioProperties {

    /**
     * MinIO 服务端的访问地址
     */
    private String endpoint;

    /**
     * MinIO 的访问账号
     */
    private String accessKey;

    /**
     * MinIO 的访问密钥
     */
    private String secretKey;

    /**
     * 默认使用的存储桶
     */
    private String bucketName;

    /**
     * 是否设置桶为公有读
     */
    private Boolean publicRead;

}
