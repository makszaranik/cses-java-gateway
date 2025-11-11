package com.example.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("backendRoutes", r -> r.path("/api/**")
                        .filters(f -> f.stripPrefix(1).tokenRelay())
                        .uri("http://host.docker.internal:8080"))
                .route("frontend", r -> r.path("/**")
                        .uri("http://host.docker.internal:3000"))
                .build();
    }
}
