package com.jobsphere.profiles_service.utils.mapper;

import com.jobsphere.profiles_service.dto.request.CreateProfileRequest;
import com.jobsphere.profiles_service.dto.response.ProfileResponse;
import com.jobsphere.profiles_service.entity.RecruiterProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "String")
public interface RecruiterMapper {

    @Mapping(target = "profile", ignore = true)
    RecruiterProfile toEntity(CreateProfileRequest request);

    void updateRecruiterProfile(RecruiterProfile profile, @MappingTarget ProfileResponse response);
}
