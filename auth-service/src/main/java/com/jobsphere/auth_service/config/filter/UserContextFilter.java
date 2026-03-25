package com.jobsphere.auth_service.config.filter;

import com.jobsphere.auth_service.context.UserContext;
import com.jobsphere.auth_service.context.UserContextHolder;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jboss.logging.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

@Component
// We implement Filter interface this is Servlet API filter which runs:
// Before each controller, For every request.
// But, Spring has no extra guarantees. Filter can be invoked multiple times for the same request
// If filter runs twice:Context may be overwritten, Context may be cleared too early, Logs get corrupted
// OncePerRequestFilter is Spring-provided abstraction over Filter.
// It Executed once per HTTP request, Prevents duplicate execution on:
// FORWARD, INCLUDE, ERROR, ASYNC dispatches
// Internally, Spring sets a request attribute flag: ALREADY_FILTERED_ATTRIBUTE
// So it knows: “This filter has already run for this request”
// So instead of implementing Filter we extended OncePerRequestFilter.
public class UserContextFilter extends OncePerRequestFilter {


    @Override
//    Spring guarantees: single execution, correct lifecycle, safer cleanup.
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest http = (HttpServletRequest) request;

//        These Headers are typically set by:
//        API Gateway or Auth Security or Security filter
        UserContext userContext = UserContext.builder()
                .userId(http.getHeader("X-User-Id"))
                .userName(http.getHeader("X-Username"))
                .tenantId(http.getHeader("X-Tenant-Id"))
                .sessionId(http.getHeader("X-Session-Id"))
//                A Request ID is a unique identifier assigned to one HTTP request.
//                It travels with the request across controller, service, repository.
                .requestId(Optional.ofNullable(http.getHeader("X-Request-Id"))
                        .orElse(UUID.randomUUID().toString()))
                .build();

        try{
            UserContextHolder.setUserContext(userContext);

            // MDC
            MDC.put("requestId", userContext.getRequestId());
            MDC.put("userId", userContext.getUserId());
            MDC.put("tenantId", userContext.getTenantId());

//            This passes request ot next filter, DispatchServlet, Controller
//            Without this request will stop here only and call will not go to controller.
            filterChain.doFilter(request, response);
        }finally {

//            Clears user's context for particular request.
            UserContextHolder.clearUserContext();

//            Prevents log corruption.
            MDC.clear();
        }
    }

}
