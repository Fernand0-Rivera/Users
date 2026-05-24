package com.test.userapi.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "springdoc.swagger-ui")
public class OpenApiConfig {

    @Bean
    public OpenAPI userApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("User API")
                        .description("REST API for user management")
                        .version("1.0"));
    }
}