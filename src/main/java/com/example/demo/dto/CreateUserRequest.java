package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
// What the client sends to create a user
public record CreateUserRequest(
    @NotBlank @Size(max = 30, message = "Username lenght can't be more than 30 characters") String username,
    @NotBlank @Size(min = 8, message = "Password must be at least 8 characters") String password)
{

}
