package com.redlink.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI redlinkOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("RedLink API")
                        .description("Backend RedLink - Social + Ecommerce")
                        .version("v1"));
    }
}
