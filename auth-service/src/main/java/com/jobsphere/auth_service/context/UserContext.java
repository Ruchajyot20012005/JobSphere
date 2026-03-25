package com.jobsphere.auth_service.context;

import lombok.Builder;
import lombok.Data;

@Data
// @Builder generates the Builder Pattern for your class.
@Builder
public class UserContext {
    private String userId;
    private String userName;
    private String tenantId;
    private String sessionId;
    private String requestId;
}
