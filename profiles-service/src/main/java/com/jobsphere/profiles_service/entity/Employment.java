package com.jobsphere.profiles_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "employment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employment {

    @Id
    @GeneratedValue
    private String id;

    @Column(name = "profile_id", nullable = false)
    private String profileId;

    private String companyName;
    private String designation;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean currentlyWorking;
    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;
}

