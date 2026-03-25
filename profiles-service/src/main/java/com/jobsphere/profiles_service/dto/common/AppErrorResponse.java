package com.jobsphere.profiles_service.dto.common;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class AppErrorResponse {
    private String errorMessage;
    private String errorCode;
    private String requestId;
    private Instant timestamp;
}
