package com.jobsphere.api_gateway.config.filter;

import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import reactor.core.publisher.Mono;




// This filter extracts user details from JWT in the API Gateway and injects them as headers
// (X-User-Id, X-Username, X-Role) so downstream microservices can perform authorization and auditing
// without decoding the token themselves.


@Component
public class JwtContextFilter implements GlobalFilter, Ordered {

    @Override
//    GatewayFilterChain → Allows passing control to next filter or downstream service.
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

//        Fetches the current security context in a reactive (non-blocking) way.
//        Holds authentication information, e.g., JWT tokens from OAuth2 Resource Server.
        return ReactiveSecurityContextHolder.getContext()
                .flatMap(securityContext -> {

//                    Checks if the current request is authenticated using a JWT.
//                    JwtAuthenticationToken → Spring Security representation of JWT authentication.
//                    jwt.getToken() → Access the actual JWT claims.
                    if (securityContext.getAuthentication() instanceof JwtAuthenticationToken token) {

                        Jwt jwt = token.getToken();

//                        Mutate the request with user info
//                        Every microservice can now read user info directly
//                        from headers without decoding JWT again.
                        ServerHttpRequest mutated = exchange.getRequest().mutate()
                                .header("X-User-Id", jwt.getSubject())
                                .header("X-Username", jwt.getClaimAsString("username"))
                                .header("X-Role", jwt.getClaimAsString("role"))
                                .build();

//                        Passes the mutated request to the next filter or downstream service.
//                        Reactive and non-blocking ensures high performance.
                        return chain.filter(exchange.mutate().request(mutated).build());
                    }
                    return chain.filter(exchange);
                })

//                If no authentication is present (e.g., public endpoints),
//                just forward the request without modifying headers.
                .switchIfEmpty(chain.filter(exchange));
    }

    @Override
    public int getOrder() {
//        Runs after UserContextGlobalFilter (-1 order).
//        Ensures requestId and sessionId headers are already
//        set before adding JWT info.
        return 0;
    }
}
