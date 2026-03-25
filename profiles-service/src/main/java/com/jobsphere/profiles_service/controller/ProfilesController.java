package com.jobsphere.profiles_service.controller;

import com.jobsphere.profiles_service.context.UserContextHolder;
import com.jobsphere.profiles_service.dto.common.ApiResponse;
import com.jobsphere.profiles_service.dto.common.Meta;
import com.jobsphere.profiles_service.dto.request.CreateProfileRequest;
import com.jobsphere.profiles_service.dto.request.DeleteProfileRequest;
import com.jobsphere.profiles_service.dto.request.UpdateProfileRequest;
import com.jobsphere.profiles_service.dto.response.ProfileResponse;
import com.jobsphere.profiles_service.service.ProfilesService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/profiles")
@AllArgsConstructor
public class ProfilesController {

    private final ProfilesService profilesService;

    @PostMapping("/me")
    public ResponseEntity<ApiResponse<ProfileResponse>> createProfile(@RequestBody @Valid CreateProfileRequest request){

        ProfileResponse response = profilesService.createProfile(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<ProfileResponse>builder()
                        .success(true)
                        .message("Profile Created successfully.")
                        .data(response)
                        .meta(Meta.builder()
                                .requestId(UserContextHolder.getUserContext().getRequestId())
                                .timestamp(Instant.now())
                                .build()
                        )
                        .build()
        );
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<ProfileResponse>> getProfile(){

        ProfileResponse response = profilesService.getProfile();

        return ResponseEntity.ok(
                ApiResponse.<ProfileResponse>builder()
                        .success(true)
                        .message("Profile Fetched successfully.")
                        .data(response)
                        .meta(Meta.builder()
                                .requestId(UserContextHolder.getUserContext().getRequestId())
                                .timestamp(Instant.now())
                                .build()
                        )
                        .build()
        );
    }

    @PutMapping("/me")
    public ResponseEntity<ApiResponse<ProfileResponse>> updateProfile(@RequestBody @Valid UpdateProfileRequest request){

        ProfileResponse response = profilesService.updateProfile(request);

        return ResponseEntity.ok(
                ApiResponse.<ProfileResponse>builder()
                        .success(true)
                        .message("Profile Updated successfully.")
                        .data(response)
                        .meta(Meta.builder()
                                .requestId(UserContextHolder.getUserContext().getRequestId())
                                .timestamp(Instant.now())
                                .build()
                        )
                        .build()
        );
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteProfile(@RequestBody @Valid DeleteProfileRequest request){
        profilesService.deleteProfile();
        return ResponseEntity.noContent().build();
    }
}
