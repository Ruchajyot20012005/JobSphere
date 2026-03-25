package com.jobsphere.auth_service.controller;

import com.jobsphere.auth_service.context.UserContextHolder;
import com.jobsphere.auth_service.dto.common.ApiResponse;
import com.jobsphere.auth_service.dto.common.Meta;
import com.jobsphere.auth_service.dto.request.LoginRequest;
import com.jobsphere.auth_service.dto.request.RegisterRequest;
import com.jobsphere.auth_service.dto.response.AuthResponse;
import com.jobsphere.auth_service.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(
            @Valid @RequestBody RegisterRequest request) {

        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<AuthResponse>builder()
                        .message("User Created Successfully")
                        .success(true)
                        .data(response)
                        .meta(
                                Meta.builder()
                                        .requestId(UserContextHolder.getUserContext().getRequestId())
                                        .timestamp(Instant.now())
                                        .build()
                        )
                        .build()
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);

        return ResponseEntity.ok().body(
                ApiResponse.<AuthResponse>builder()
                        .message("User Fetched Successfully")
                        .success(true)
                        .data(response)
                        .meta(
                                Meta.builder()
                                        .requestId(UserContextHolder.getUserContext().getRequestId())
                                        .timestamp(Instant.now())
                                        .build()
                        )
                        .build()
        );
    }
}
