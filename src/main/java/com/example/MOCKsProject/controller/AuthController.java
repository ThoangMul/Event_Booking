package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.LoginRequest;
import com.example.MOCKsProject.dto.register.RegisterRequest;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.service.AuthService;
import com.example.MOCKsProject.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    // REGISTER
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

        try {
            User savedUser = authService.register(req);

            Map<String, Object> data = new LinkedHashMap<>();
            data.put("userId", savedUser.getId());
            data.put("fullName", savedUser.getFullName());
            data.put("email", savedUser.getEmail());

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("success", true);
            response.put("message", "Registration successful");
            response.put("data", data);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (IllegalArgumentException ex) {
            Map<String, String> error = new LinkedHashMap<>();
            error.put("field", "email");
            error.put("message", ex.getMessage());

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("success", false);
            response.put("message", "Validation failed");
            response.put("errors", List.of(error));

            return ResponseEntity.unprocessableEntity().body(response);
        }
    }

    // LOGIN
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

        try {
            String token = authService.login(req.getEmail(), req.getPassword());
            Date expireAt = jwtService.extractExpiration(token);

            // Convert sang Tokyo time
            ZonedDateTime expireJST = expireAt.toInstant().atZone(ZoneId.of("Asia/Tokyo"));
            String formattedExpire = expireJST.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

            Map<String, Object> data = new LinkedHashMap<>();
            data.put("accessToken", token);
            data.put("expire", formattedExpire);

            Map<String, Object> response = new LinkedHashMap<>();
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("data", data);

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException ex) {
            Map<String, Object> response = new LinkedHashMap<>();
            response.put("success", false);
            response.put("message", "Invalid email or password");

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
}
