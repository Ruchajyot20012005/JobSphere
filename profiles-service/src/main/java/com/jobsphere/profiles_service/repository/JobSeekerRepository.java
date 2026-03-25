package com.jobsphere.profiles_service.repository;

import com.jobsphere.profiles_service.entity.JobSeekerProfile;
import com.jobsphere.profiles_service.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JobSeekerRepository extends JpaRepository<JobSeekerProfile, String> {

    Optional<JobSeekerRepository> findByProfileId(String profileId);

}
