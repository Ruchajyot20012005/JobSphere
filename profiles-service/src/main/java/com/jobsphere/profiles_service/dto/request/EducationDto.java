package com.jobsphere.profiles_service.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EducationDto {

    private String Id;
    private String degree;
    private String institution;
    private Integer startYear;
    private Integer endYear;
    private String grade;
}
