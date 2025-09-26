package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.login.LoginRequest;
import com.example.MOCKsProject.dto.register.RegisterRequest;
import com.example.MOCKsProject.dto.register.RegisterResponse;
import com.example.MOCKsProject.dto.token.TokenResponse;
import com.example.MOCKsProject.service.AuthService;
import com.example.MOCKsProject.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
    }

    // ================= REGISTER =================
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            List<String> order = List.of("fullName", "email", "password");

            List<Map<String, String>> errors = bindingResult.getFieldErrors().stream()
                    .sorted(Comparator.comparingInt(err -> order.indexOf(err.getField())))
                    .map(err -> {
                        Map<String, String> e = new LinkedHashMap<>();
                        e.put("field", err.getField());
                        e.put("message", err.getDefaultMessage());
                        return e;
                    })
                    .toList();

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("success", false);
            response.put("message", "Validation failed");
            response.put("errors", errors);

            return ResponseEntity.unprocessableEntity().body(response);
        }

        RegisterResponse savedUser = authService.register(req);

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("userId", savedUser.getUserId());
        data.put("fullName", savedUser.getFullName());
        data.put("email", savedUser.getEmail());

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", true);
        response.put("message", "Registration successful");
        response.put("data", data);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            List<String> order = List.of("email", "password");

            List<Map<String, String>> errors = bindingResult.getFieldErrors().stream()
                    .sorted(Comparator.comparingInt(err -> order.indexOf(err.getField())))
                    .map(err -> {
                        Map<String, String> e = new LinkedHashMap<>();
                        e.put("field", err.getField());
                        e.put("message", err.getDefaultMessage());
                        return e;
                    })
                    .toList();

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("success", false);
            response.put("message", "Validation failed");
            response.put("errors", errors);

            return ResponseEntity.unprocessableEntity().body(response);
        }

        TokenResponse tokenResponse = authService.login(req.getEmail(), req.getPassword());

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", true);
        response.put("message", "Login successful");
        response.put("data", tokenResponse);

        return ResponseEntity.ok(response);
    }
}
