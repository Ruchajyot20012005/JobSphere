package com.jobsphere.auth_service.utils;

import com.jobsphere.auth_service.dto.request.RegisterRequest;
import com.jobsphere.auth_service.dto.response.AuthResponse;
import com.jobsphere.auth_service.entity.Users;
import org.mapstruct.Mapper;

// @Mapper → Marks this interface for MapStruct code generation.
// componentModel = "spring" → MapStruct generates a Spring Bean,
// You can inject it using @Autowired / constructor injection
@Mapper(componentModel="spring")
public interface UserMapper {

    Users toUser(RegisterRequest request);
    AuthResponse toAuthResponse(Users user);
}
