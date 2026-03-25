package com.jobsphere.api_gateway.config.filter;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.util.Optional;
import java.util.UUID;



//This global filter ensures every request passing through the API Gateway has a consistent user
//context, request ID, session ID, and role headers, allowing downstream services to perform
//authorization, logging, and tracing in a reactive, non-blocking way.

@Component

//GlobalFilter → Runs for every request passing through the API Gateway.
//Ordered → Lets us control execution order (negative value = runs early).
public class UserContextGlobalFilter implements GlobalFilter, Ordered {

    @Override
//    ServerWebExchange → Represents the HTTP request + response in reactive Spring WebFlux.
//    GatewayFilterChain → Lets you continue the chain after processing.
//    This is the core method that executes for every request.
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

//        Fetches the original incoming request.
//        Needed to read headers or mutate the request.
        ServerHttpRequest request = exchange.getRequest();

//        requestId → trace this request in logs across microservices
        String requestId = Optional
                .ofNullable(request.getHeaders().getFirst("X-Request-Id"))
                .orElse(UUID.randomUUID().toString());

//        sessionId → track user session across requests
        String sessionId = Optional
                .ofNullable(request.getHeaders().getFirst("X-Session-Id"))
                .orElse(UUID.randomUUID().toString());

//        These are expected to be added by Auth Service / JWT validation.
//        If the request isn’t authenticated, these could be null.
        String userId = request.getHeaders().getFirst("X-User-Id");
        String username = request.getHeaders().getFirst("X-Username");
        String role = request.getHeaders().getFirst("X-Role");

//        .mutate() → Creates a copy of the request with modified headers.
//        Ensures all downstream services always receive these headers.
//        If userId, username, role are null → sets empty string to avoid nulls.
//        This standardizes user context propagation across microservices.
        ServerHttpRequest mutatedRequest = request.mutate()
                .header("X-Request-Id", requestId)
                .header("X-Session-Id", sessionId)
                .header("X-User-Id", userId == null ? "" : userId)
                .header("X-Username", username == null ? "" : username)
                .header("X-Role", role == null ? "" : role)
                .build();

//        Passes the modified request to the next filter or target service.
//        Keeps WebFlux chain reactive (non-blocking).
        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    @Override
    public int getOrder() {

//        Negative order → runs before most other filters.
//        Ensures requestId, sessionId, and user context headers exist
//        before any logging, auth, or routing.
        return -1;
    }
}
