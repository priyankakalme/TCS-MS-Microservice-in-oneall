package com.tcs.MS_APIGateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringCloudConfigration {

    @Bean
    RouteLocator gatewayRoute(RouteLocatorBuilder builder){
        return
                builder
                        .routes()
                        .route("loanService",r->r.path("/loan/api/v1.0/**")
                        .filters(f->f.addResponseHeader("X-Response-Header","Loan"))
                                .uri("http://localhost:9090"))
                                .build();
    }
    //HelloService
    @Bean
    RouteLocator gatewayRouteHello(RouteLocatorBuilder builder){
        return
                builder
                        .routes()
                        .route("homeService",r->r.path("/home/v1.0/**")
                                .filters(f->f.addResponseHeader("X-Response-Header","Loan"))
                                .uri("http://localhost:9093"))
                        .build();
    }
}
