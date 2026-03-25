package com.jobsphere.auth_service.service.impl;

import com.jobsphere.auth_service.dto.request.LoginRequest;
import com.jobsphere.auth_service.dto.request.RegisterRequest;
import com.jobsphere.auth_service.dto.response.AuthResponse;
import com.jobsphere.auth_service.entity.Users;
import com.jobsphere.auth_service.exception.DuplicateEmailException;
import com.jobsphere.auth_service.exception.InvalidCredentialsException;
import com.jobsphere.auth_service.exception.ResourceNotFoundException;
import com.jobsphere.auth_service.repository.UserRepository;
import com.jobsphere.auth_service.service.AuthService;
import com.jobsphere.auth_service.utils.IdGenerator;
import com.jobsphere.auth_service.utils.JwtUtils;
import com.jobsphere.auth_service.utils.UserMapper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class AuthServiceImpl implements AuthService {

    @Value("${jwt.expiry}")
    private long expiry;

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserMapper userMapper;
    private final JwtUtils jwtUtils;

    AuthServiceImpl(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder,
                    UserMapper userMapper, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userMapper = userMapper;
        this.jwtUtils = jwtUtils;
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        Users user = userRepository.findByEmailAndIsactiveTrue(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if(!bCryptPasswordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new InvalidCredentialsException("Invalid Credentials");
        }

        AuthResponse response = userMapper.toAuthResponse(user);
        response.setUserId(user.getId());
        response.setAccessToken(jwtUtils.generateToken(user));
        response.setExpiresIn(expiry/1000);

        return response;
    }

    @Transactional
    @Override
    public AuthResponse register(RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new DuplicateEmailException("Email is already registered");
        }

        Users user = userMapper.toUser(request);

        user.setId(IdGenerator.generateId());
        user.setIsactive(true);
        user.setPassword(bCryptPasswordEncoder.encode(request.getPassword()));
        user.setCreatedAt(Instant.now());
        user.setUpdatedAt(Instant.now());

        userRepository.save(user);

        AuthResponse response = userMapper.toAuthResponse(user);
        response.setAccessToken(jwtUtils.generateToken(user));
        response.setExpiresIn(expiry/1000);

        return response;
    }
}
