package com.jobsphere.profiles_service.repository;

import com.jobsphere.profiles_service.entity.Profile;
import com.jobsphere.profiles_service.entity.RecruiterProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RecruiterRepository extends JpaRepository<RecruiterProfile, String> {

    Optional<RecruiterRepository> findByProfileId(String profileId);
}
