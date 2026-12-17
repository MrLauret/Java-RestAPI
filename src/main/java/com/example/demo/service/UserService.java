package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private PasswordEncoder password_encoder;

    // Constructor Injection: Spring automatically passes UserRepository here
    public UserService(UserRepository userRepository, PasswordEncoder password_encoder) {
        this.userRepository = userRepository;
        this.password_encoder = password_encoder;
    }

    public UserResponse createUser(CreateUserRequest request) {
        String hashed_password = password_encoder.encode(request.password());

        User user = new User(request.username(), hashed_password);
        User savedUser = userRepository.save(user);

        return new UserResponse(savedUser.getId(), savedUser.getUsername());
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(u -> new UserResponse(u.getId(), u.getUsername()))
                .toList();
    }

    public UserResponse getById(IdRequest request) {
        // 1. Access the ID from the record, fetch the entity, and handle missing users
        User user = userRepository.findById(request.id())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        // 2. Map the entity fields to your UserResponse record
        return new UserResponse(user.getId(), user.getUsername());
    }
}
