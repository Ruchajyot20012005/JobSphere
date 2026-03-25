package com.jobsphere.profiles_service.repository;

import com.jobsphere.profiles_service.entity.Education;
import com.jobsphere.profiles_service.entity.Preference;
import com.jobsphere.profiles_service.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PreferenceRepository extends JpaRepository<Preference, String> {

    Preference findByProfileId(String profileId);

}
