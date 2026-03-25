package com.jobsphere.profiles_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "job_seeker_profile")
public class JobSeekerProfile {

    @Id
    @Column(length = 64)
    private String id;

    @Column(name = "profile_id", nullable = false, unique = true)
    private String profileId;

    private Integer totalExperienceYears;
    private Double currentCtc;
    private Integer noticePeriodDays;
}

