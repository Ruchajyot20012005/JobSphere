package com.jobsphere.profiles_service.utils.mapper;

import com.jobsphere.profiles_service.dto.request.CreateProfileRequest;
import com.jobsphere.profiles_service.dto.request.EducationDto;
import com.jobsphere.profiles_service.dto.response.ProfileResponse;
import com.jobsphere.profiles_service.entity.JobSeekerProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "String")
public interface JobSeekerMapper {

    @Mapping(target = "profile", ignore = true)
    JobSeekerProfile toEntity(CreateProfileRequest request);

    void updateJobSeekerProfile(JobSeekerProfile profile, @MappingTarget ProfileResponse response);

}
