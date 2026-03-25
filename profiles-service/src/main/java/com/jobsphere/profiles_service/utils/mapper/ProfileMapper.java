package com.jobsphere.profiles_service.utils.mapper;

import com.jobsphere.profiles_service.dto.request.CreateProfileRequest;
import com.jobsphere.profiles_service.dto.response.ProfileResponse;
import com.jobsphere.profiles_service.entity.Profile;
import org.mapstruct.Mapper;

@Mapper(componentModel = "String")
public interface ProfileMapper {

    Profile toEntity(CreateProfileRequest request);

    ProfileResponse toResponse(Profile profile);
}
