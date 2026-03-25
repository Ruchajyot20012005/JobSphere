package com.jobsphere.profiles_service.dto.request;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class EmploymentDto {

    private String id;
    private String companyName;
    private String designation;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
    private Boolean currentlyWorking;
    private String location;
}
