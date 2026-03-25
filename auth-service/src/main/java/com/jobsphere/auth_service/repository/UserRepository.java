package com.jobsphere.auth_service.repository;

import com.jobsphere.auth_service.entity.Users;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, @NonNull String> {

    Optional<Users> findByEmailAndIsactiveTrue(String email);
    boolean existsByEmail(String email);

}
