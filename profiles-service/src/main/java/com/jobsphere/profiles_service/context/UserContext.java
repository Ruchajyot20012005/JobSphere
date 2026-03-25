package com.jobsphere.profiles_service.context;

import com.jobsphere.profiles_service.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data
// @Builder generates the Builder Pattern for your class.
@Builder
public class UserContext {
    private String userId;
    private Role role;
    private String userName;
    private String tenantId;
    private String sessionId;
    private String requestId;
}
