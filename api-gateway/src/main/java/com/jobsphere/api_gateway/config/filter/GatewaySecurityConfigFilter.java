package com.jobsphere.api_gateway.config.filter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

//Marks this class as a Spring configuration class
//Spring will scan it and create beans defined inside
@Configuration

//Spring Cloud Gateway is reactive by design, so even if your system is not reactive,
//the Gateway itself MUST use WebFlux & WebFluxSecurity.
//Enables Spring Security for Reactive apps
//Required because Spring Cloud Gateway is WebFlux-based
//If you use @EnableWebSecurity → ❌ won’t work here
@EnableWebFluxSecurity

//This class defines security rules for the Gateway.
public class GatewaySecurityConfigFilter {

    @Bean

//    SecurityWebFilterChain = reactive version of SecurityFilterChain
//    Controls: Authentication, Authorization, CSRF, Filters
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

//        CSRF is mainly for: Browser-based apps, Form submissions with cookies.
//        authorizeExchange → define access rules
//        anyExchange() → all routes
//        permitAll() → allow without authentication
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(auth -> auth
                        // These endpoints do NOT require a token
                        .pathMatchers("/auth/**","/actuator/health", "/jobs/**", "/", "/about")
                        .permitAll()

//                        Every other request
//                        MUST contain a valid JWT
//                        Otherwise → 401 Unauthorized
                        .anyExchange().authenticated())
//                API Gateway is acting as:
//                OAuth2 Resource Server
//                It validates JWT tokens issued by Auth Service
//                It protects all routes, except the ones you explicitly allow
//                This tells Spring: “This gateway is an OAuth2 Resource Server and uses JWT tokens.”
                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(Customizer.withDefaults()))
                .build();
    }
}
