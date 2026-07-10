package com.teamorbit.orbit.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI orbitOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Orbit API")
                .description("Community Event Management Platform - Auth, Events, RSVPs, Comments, Admin")
                .version("v0.1"));
    }
}
