package com.example.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder,
                                     @Value("${host.core}") String coreHost,
                                     @Value("${host.frontend}") String frontendHost
    ) {
        return builder.routes()
                .route("backendRoutes", r -> r.path("/api/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri(coreHost))
                .route("frontend", r -> r.path("/**")
                        .uri(frontendHost))
                .build();
    }
}
