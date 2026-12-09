package com.blumbit.market_service.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    public OpenAPI marketServiceOpenApi() {
        return new OpenAPI()
                    .info(new Info()
                        .title("market Service API")
                        .version("1.0.0")
                        .description("API documentation Market Service"));
    }
}
