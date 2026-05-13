package com.np.OnlineCourseMS.Dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record RegisterRequest (
        @NotBlank(message = "username is required")
        String username,
        @NotBlank(message = "password is required")
        String password,
        @NotBlank(message = "invalid email")
        String email,
        String address,
        String education,
        List<String> experties,
        @NotBlank(message = "userType is required")
        String userType
){
}
