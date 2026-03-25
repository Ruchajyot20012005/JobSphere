package com.jobsphere.profiles_service.utils.mapper;

import com.jobsphere.profiles_service.dto.request.EducationDto;
import com.jobsphere.profiles_service.dto.request.EmploymentDto;
import com.jobsphere.profiles_service.dto.response.ProfileResponse;
import com.jobsphere.profiles_service.entity.Education;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;


// @Mapper → Marks this interface for MapStruct code generation.
// componentModel = "spring" → MapStruct generates a Spring Bean,
// You can inject it using @Autowired / constructor injection
@Mapper(componentModel = "String")
public interface EducationMapper {

    @Mapping(target = "profile", ignore = true)
    Education toEntity(EducationDto educationDto);

    List<EmploymentDto> toEducationDtoList(List<Education> educations);

    default void updateEducation(List<Education> education, @MappingTarget ProfileResponse response){
        response.setEmployment(toEducationDtoList(education));
    };
}
