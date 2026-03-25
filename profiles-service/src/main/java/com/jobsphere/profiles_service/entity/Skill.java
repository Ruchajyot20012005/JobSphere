package com.jobsphere.profiles_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "skill")
public class Skill {

    @Id
    @Column(length = 64)
    private String id;

    @Column(name = "profile_id", nullable = false)
    private String profileId;

    @Column(columnDefinition = "jsonb", nullable = false)
    private List<String> skills;
}

