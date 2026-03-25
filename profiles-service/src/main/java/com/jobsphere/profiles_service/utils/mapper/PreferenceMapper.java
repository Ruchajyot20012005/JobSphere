package com.jobsphere.profiles_service.utils.mapper;

import com.jobsphere.profiles_service.dto.request.PreferenceDto;
import com.jobsphere.profiles_service.dto.response.ProfileResponse;
import com.jobsphere.profiles_service.entity.Preference;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "String")
public interface PreferenceMapper {

    @Mapping(target = "profile", ignore = true)
    PreferenceMapper toEntity(PreferenceDto preferenceDto);

    void updatePreferences(Preference preference, @MappingTarget ProfileResponse response2);
}
