package com.jobsphere.profiles_service.dto.common;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class Meta {
    private String requestId;
    private Instant timestamp;

}
