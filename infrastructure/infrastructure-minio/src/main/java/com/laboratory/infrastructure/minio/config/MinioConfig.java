package com.laboratory.infrastructure.minio.config;

import com.laboratory.infrastructure.minio.properties.MinioProperties;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.SetBucketPolicyArgs;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Minio 配置
 */
@Configuration
public class MinioConfig {

    /**
     * 初始化 MinioClient
     *
     * @param minioProperties
     * @return
     */
    @Bean
    public MinioClient minioClient(MinioProperties minioProperties) {
        return MinioClient.builder()
                .endpoint(minioProperties.getEndpoint())
                .credentials(minioProperties.getAccessKey(), minioProperties.getSecretKey())
                .build();
    }

    /**
     * 初始化 Bucket
     *
     * @param minioClient
     * @param minioProperties
     * @return
     */
    @Bean
    public ApplicationRunner minioInitializer(MinioClient minioClient, MinioProperties minioProperties) {
        return args -> {
            boolean bucketExists = minioClient.bucketExists(
                    BucketExistsArgs.builder()
                            .bucket(minioProperties.getBucketName())
                            .build()
            );
            if (!bucketExists) {
                minioClient.makeBucket(
                        MakeBucketArgs.builder()
                                .bucket(minioProperties.getBucketName())
                                .build()
                );
            }
            if (minioProperties.getPublicRead()) {
                String bucketPolicy = """
                        {
                          "Version": "2012-10-17",
                          "Statement": [
                            {
                                "Effect": "Allow",
                                "Principal": {"AWS": ["*"]},
                                "Action": ["s3:GetObject"],
                                "Resource": ["arn:aws:s3:::%s/*"]
                            }
                          ]
                        }
                        """.formatted(minioProperties.getBucketName());
                minioClient.setBucketPolicy(
                        SetBucketPolicyArgs.builder()
                                .bucket(minioProperties.getBucketName())
                                .config(bucketPolicy)
                                .build()
                );
            }
        };
    }

}
