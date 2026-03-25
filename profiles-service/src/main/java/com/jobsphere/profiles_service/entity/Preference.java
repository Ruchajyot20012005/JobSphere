package com.jobsphere.profiles_service.entity;

import com.jobsphere.profiles_service.enums.JobType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "preference")
public class Preference {

    @Id
    @Column(length = 64)
    private String id;

    @Column(name = "profile_id", nullable = false)
    private String profileId;

    private Long expectedSalaryMin;
    private Long expectedSalaryMax;

    private String currency;

    @Enumerated(EnumType.STRING)
    private JobType preferredJobType;

    @Column(columnDefinition = "jsonb")
    private String preferredLocations;

    private Boolean willingToRelocate = false;

    private Integer noticePeriodDays;

}

