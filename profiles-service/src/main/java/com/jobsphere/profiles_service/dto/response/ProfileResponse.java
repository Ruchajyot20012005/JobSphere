package com.jobsphere.profiles_service.dto.response;

import com.jobsphere.profiles_service.dto.request.EducationDto;
import com.jobsphere.profiles_service.dto.request.EmploymentDto;
import com.jobsphere.profiles_service.dto.request.PreferenceDto;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProfileResponse {

    private String profileId;
    private String userId;
    private String role;

    //    Basic common details
    private String fullName;
    private String email;
    private String phone;
    private String location;
    private String headline;
    private String summary;

    //    Job Seeker's details
    private Integer totalExperienceYears;
    private Double currentCtc;
    private Double expectedCtc;
    private Integer noticePeriodDays;
    private List<String> skills;
    private List<EducationDto> education;
    private List<EmploymentDto> employment;
    private PreferenceDto preference;
    private String resumeUrl;

    //    Recruiter's details
    private String companyName;
    private String companyDescription;
    private String companyWebsite;
    private String designation;
}
