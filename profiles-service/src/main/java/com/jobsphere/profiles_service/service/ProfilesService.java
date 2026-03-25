package com.jobsphere.profiles_service.service;

import com.jobsphere.profiles_service.dto.request.CreateProfileRequest;
import com.jobsphere.profiles_service.dto.request.UpdateProfileRequest;
import com.jobsphere.profiles_service.dto.response.ProfileResponse;

public interface ProfilesService {

    ProfileResponse createProfile(CreateProfileRequest request);

    ProfileResponse updateProfile(UpdateProfileRequest request);

    ProfileResponse getProfile();

    void deleteProfile();
}
