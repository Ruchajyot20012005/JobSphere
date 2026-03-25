package com.jobsphere.profiles_service.entity;

import com.jobsphere.profiles_service.enums.ProfileStatus;
import com.jobsphere.profiles_service.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "profile")
public class Profile {

    @Id
    @Column(length = 64)
    private String id;

    @Column(name = "user_id", nullable = false, unique = true, length = 64)
    private String userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Version
    private Long version;

    @Enumerated(EnumType.STRING)
    private ProfileStatus status;

    private String fullName;
    private String email;
    private String phone;
    private String location;
    private String headline;
    private String summary;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

//    Runs automatically before insert
//    So when new profile is saved → timestamps are set automatically.
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

//    Runs automatically before update
//    Only updates updatedAt.
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
