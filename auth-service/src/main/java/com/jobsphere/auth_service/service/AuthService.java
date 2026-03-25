package com.jobsphere.auth_service.service;

import com.jobsphere.auth_service.dto.request.LoginRequest;
import com.jobsphere.auth_service.dto.request.RegisterRequest;
import com.jobsphere.auth_service.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse login(LoginRequest request);
    AuthResponse register(RegisterRequest request);
}
