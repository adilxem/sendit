package com.logistics.order.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SendIt - Logistics Order Management API")
                        .version("1.0.0")
                        .description("A simplified logistics order management system for creating, tracking, and managing shipments/orders")
                        .contact(new Contact()
                                .name("SendIt Support")
                                .email("support@sendit.com")));
    }
}

