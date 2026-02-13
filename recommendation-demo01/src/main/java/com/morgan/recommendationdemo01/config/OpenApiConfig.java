package com.morgan.recommendationdemo01.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(Arrays.asList(new Server()
                        .url("http://localhost:8080")
                        .description("本地开发环境")))
                .info(new Info()
                        .title("你的API标题")
                        .version("2.6.0")
                        .description("API描述信息"));
    }
}