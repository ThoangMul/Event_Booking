package com.example.MOCKsProject.service;

import com.example.MOCKsProject.dto.register.RegisterRequest;
import com.example.MOCKsProject.dto.register.RegisterResponse;
import com.example.MOCKsProject.dto.token.TokenResponse;
import com.example.MOCKsProject.entity.Role;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.exception.InvalidCredentialsException;
import com.example.MOCKsProject.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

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

    // REGISTER
    public RegisterResponse register(RegisterRequest req) {
        if (userRepo.findByEmail(req.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email is already registered");
        }

        User user = new User();
        user.setFullName(req.getFullName());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(req.getRole() == null ? Role.USER : req.getRole());

        User saved = userRepo.save(user);
        return new RegisterResponse(saved.getId(), saved.getFullName(), saved.getEmail());
    }

    // LOGIN (trả về TokenResponse)
    public TokenResponse login(String email, String password) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException());

        if (!encoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException();
        }

        String token = jwtService.generateToken(user);
        Date expireAt = jwtService.extractExpiration(token);

        String formattedExpire = expireAt.toInstant()
                .atZone(ZoneId.of("UTC"))
                .format(DateTimeFormatter.ISO_INSTANT);

        return new TokenResponse(token, formattedExpire);
    }

}

