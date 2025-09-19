package com.example.MOCKsProject.service;


import com.example.MOCKsProject.dto.RegisterRequest;
import com.example.MOCKsProject.entity.Role;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.swing.*;

@Service
public class AuthService {
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepo, PasswordEncoder encoder, JwtService jwtService) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    // Đăng ký
    public User register(RegisterRequest req) {
        if (userRepo.findByEmail(req.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email is already registered");
        }

        User user = new User();
        user.setFullName(req.getFullName());
        user.setEmail(req.getEmail());
        // encode password rồi set
        user.setPassword(encoder.encode(req.getPassword()));
        // nếu dùng Enum
        user.setRole(Role.USER);

        return userRepo.save(user);
    }

    // Đăng nhập
    public String login(String email, String password) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        // So sánh mật khẩu nhập vào với mật khẩu đã hash trong DB
        if (!encoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        // Sinh JWT token
        return jwtService.generateToken(user);
    }
}


