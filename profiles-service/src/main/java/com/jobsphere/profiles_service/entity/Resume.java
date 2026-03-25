package com.jobsphere.profiles_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "resume")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resume {

    @Id
    @GeneratedValue
    private String id;

    @Column(name = "profile_id", nullable = false, unique = true)
    private String profileId;

    private String fileName;
    private String fileUrl;
    private LocalDateTime uploadedAt;
}

