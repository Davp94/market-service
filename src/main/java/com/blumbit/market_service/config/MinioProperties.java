package com.blumbit.market_service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ConfigurationProperties(prefix = "minio")
public class MinioProperties {
    private String endpoint = "http://localhost:9000";
    private String accesKey="minioadmin";
    private String secretKey="minioadmin";
    private String bucket = "market-files";
    private String region = "us-east-1";
}
