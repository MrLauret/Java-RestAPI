package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.config.SecurityConfig;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private SecurityConfig securityConfig;

    // Constructor Injection: Spring automatically passes UserRepository here
    public UserService(UserRepository userRepository, SecurityConfig securityConfig) {
        this.userRepository = userRepository;
        this.securityConfig = securityConfig;
    }

    public UserResponse createUser(CreateUserRequest request) {
        // 1. Convert DTO -> Model
        User user = new User(request.username(), request.);

        // 2. Save to PostgreSQL
        User savedUser = userRepository.save(user);

        // 3. Convert Model -> Response DTO
        return new UserResponse(savedUser.getId(), savedUser.getUsername());
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(u -> new UserResponse(u.getId(), u.getUsername()))
                .toList();
    }

    public UserResponse get_by_id(IdRequest request) {
        userRepository.findAll().
    }
}
