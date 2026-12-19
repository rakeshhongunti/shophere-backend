package com.shophere.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Enter a valid email")
        String email,

        @NotBlank(message = "Password cannot be empty")
        String password
) {}
