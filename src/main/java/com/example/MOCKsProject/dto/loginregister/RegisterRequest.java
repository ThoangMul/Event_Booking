package com.example.MOCKsProject.dto.loginregister;

import com.example.MOCKsProject.entity.loginregister.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record RegisterRequest (
        @NotBlank(message = "Full name is required")
        String fullName,

        @Email(message = "Invalid email format")
        @NotNull(message = "Email is required")
        String email,

        @NotNull(message = "Password is required")
        String password,

        Role role,

        String location,

        BigDecimal latitude,

        BigDecimal longitude
) {
}
