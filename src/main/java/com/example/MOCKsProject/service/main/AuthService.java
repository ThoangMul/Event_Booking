package com.example.MOCKsProject.service.main;

import com.example.MOCKsProject.dto.register.RegisterRequest;
import com.example.MOCKsProject.dto.register.RegisterResponse;
import com.example.MOCKsProject.dto.token.TokenResponse;
import com.example.MOCKsProject.entity.main.Role;
import com.example.MOCKsProject.entity.main.User;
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
        user.setLocation(req.getLocation());
        user.setLatitude(req.getLatitude());
        user.setLongitude(req.getLongitude());

        User saved = userRepo.save(user);
        return new RegisterResponse(saved.getId(), saved.getFullName(), saved.getEmail());
    }

    // LOGIN (trả về TokenResponse)
    public TokenResponse login(String email, String password) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        String token = jwtService.generateToken(user);
        Date expireAt = jwtService.extractExpiration(token);
        ZonedDateTime expireJST = expireAt.toInstant().atZone(ZoneId.of("Asia/Tokyo"));
        String formattedExpire = expireJST.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        return new TokenResponse(token, formattedExpire);
    }
}

