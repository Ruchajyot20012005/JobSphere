package com.jobsphere.profiles_service.repository;

import com.jobsphere.profiles_service.entity.Profile;
import com.jobsphere.profiles_service.enums.ProfileStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, String> {

    Optional<Profile> findByUserIdAndStatus(String userId, ProfileStatus status);
    Optional<Profile> findByUserId(String userId);
}
