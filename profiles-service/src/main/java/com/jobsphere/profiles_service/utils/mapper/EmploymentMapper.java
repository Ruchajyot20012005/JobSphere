package com.jobsphere.profiles_service.utils.mapper;

import com.jobsphere.profiles_service.dto.request.EmploymentDto;
import com.jobsphere.profiles_service.dto.response.ProfileResponse;
import com.jobsphere.profiles_service.entity.Employment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "String")
public interface EmploymentMapper {

    @Mapping(target = "profile", ignore = true)
    Employment toEntity(EmploymentDto employmentDto);

    List<EmploymentDto> toEmploymenDTOtList(List<Employment> employments);

    default void updateEmployment(List<Employment> employment, @MappingTarget ProfileResponse response) {
        response.setEmployment(toEmploymenDTOtList(employment));
    };
}
