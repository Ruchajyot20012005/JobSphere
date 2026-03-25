package com.jobsphere.auth_service.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private String userId;
    private String username;
    private String email;
    private String role;

    private String accessToken;
    private Long expiresIn;
}
