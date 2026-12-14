package com.example.demo.service;

import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    // Constructor Injection: Spring automatically passes UserRepository here
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse createUser(UserRequest request) {
        // 1. Convert DTO -> Model
        User user = new User(request.username());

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
}
