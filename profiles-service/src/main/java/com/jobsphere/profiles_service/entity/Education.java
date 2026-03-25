package com.jobsphere.profiles_service.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "education")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Education {

    @Id
    @Column(length = 64)
    private String id;

    @Column(name = "profile_id", nullable = false)
    private String profileId;

    private String degree;
    private String institution;
    private Integer startYear;
    private Integer endYear;
    private String grade;

}

