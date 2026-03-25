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
@Table(name = "recruiter_profile")
public class RecruiterProfile {

    @Id
    @Column(length = 64)
    private String id;

    @Column(name = "profile_id", nullable = false, unique = true)
    private String profileId;

    private String companyName;
    private String companyWebsite;
    private String designation;

    @Column(columnDefinition = "TEXT")
    private String companyDescription;

}

