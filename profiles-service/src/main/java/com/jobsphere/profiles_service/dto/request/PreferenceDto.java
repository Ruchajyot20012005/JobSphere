package com.jobsphere.profiles_service.dto.request;

import com.jobsphere.profiles_service.enums.JobType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PreferenceDto {

    private Long expectedSalaryMin;
    private Long expectedSalaryMax;
    private String currency;
    private JobType preferredJobType;
    private String preferredLocations;
    private Boolean willingToRelocate = false;
    private Integer noticePeriodDays;
}
