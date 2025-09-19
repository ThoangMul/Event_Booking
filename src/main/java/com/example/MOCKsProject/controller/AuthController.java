package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.LoginRequest;
import com.example.MOCKsProject.dto.RegisterRequest;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Register
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            List<Map<String, String>> errors = bindingResult.getFieldErrors().stream()
                    .map(err -> Map.of("field", err.getField(), "message", err.getDefaultMessage()))
                    .toList();

            return ResponseEntity.unprocessableEntity().body(Map.of(
                    "success", false,
                    "message", "Validation failed",
                    "errors", errors
            ));
        }

        try {
            User savedUser = authService.register(req);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "success", true,
                    "message", "Registration successful",
                    "data", Map.of(
                            "userId", savedUser.getId(),
                            "fullName", savedUser.getFullName(),
                            "email", savedUser.getEmail()
                    )
            ));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.unprocessableEntity().body(Map.of(
                    "success", false,
                    "message", "Validation failed",
                    "errors", List.of(Map.of("field", "email", "message", ex.getMessage()))
            ));
        }
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            List<Map<String, String>> errors = bindingResult.getFieldErrors().stream()
                    .map(err -> Map.of("field", err.getField(), "message", err.getDefaultMessage()))
                    .toList();

            return ResponseEntity.unprocessableEntity().body(Map.of(
                    "success", false,
                    "message", "Validation failed",
                    "errors", errors
            ));
        }

        try {
            String token = authService.login(req.getEmail(), req.getPassword());
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Login successful",
                    "data", Map.of("accessToken", token, "expire", "2025-07-31T23:59:59Z")
            ));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                    "success", false,
                    "message", "Invalid email or password"
            ));
        }
    }
}

