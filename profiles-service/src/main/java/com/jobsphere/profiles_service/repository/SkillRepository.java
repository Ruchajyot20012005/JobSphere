package com.jobsphere.profiles_service.repository;

import com.jobsphere.profiles_service.entity.Profile;
import com.jobsphere.profiles_service.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SkillRepository extends JpaRepository<Skill, String> {

    Skill findByProfileId(String profileId);

}
