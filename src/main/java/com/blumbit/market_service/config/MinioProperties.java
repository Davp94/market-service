package com.blumbit.market_service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ConfigurationProperties(prefix = "minio")
public class MinioProperties {
    private String endpoint = "http://localhost:8333";
    private String accessKey="admin";
    private String secretKey="minioadmin";
    private String bucket = "my-bucket";
    private String region = "us-east-1";
}
