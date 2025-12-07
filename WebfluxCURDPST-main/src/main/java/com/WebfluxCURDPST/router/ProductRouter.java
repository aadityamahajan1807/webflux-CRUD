package com.WebfluxCURDPST.router;

import com.WebfluxCURDPST.handler.ProductHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class ProductRouter {

    @Bean
    public RouterFunction<ServerResponse> route(ProductHandler handler) {
        return RouterFunctions
                .route(POST("/products").and(accept(MediaType.APPLICATION_JSON)), handler::create)
                .andRoute(GET("/products").and(accept(MediaType.APPLICATION_JSON)), handler::getAll)
                .andRoute(GET("/products/{id}").and(accept(MediaType.APPLICATION_JSON)), handler::getById)
                .andRoute(PUT("/products/{id}").and(accept(MediaType.APPLICATION_JSON)), handler::update)
                .andRoute(DELETE("/products/{id}").and(accept(MediaType.APPLICATION_JSON)), handler::delete);
    }
}
