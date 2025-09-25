package com.example.MOCKsProject.service.loginregister;

import com.example.MOCKsProject.dto.loginregister.AuthRequest;
import com.example.MOCKsProject.dto.loginregister.AuthResponse;
import com.example.MOCKsProject.dto.loginregister.RegisterRequest;
import com.example.MOCKsProject.dto.loginregister.RegisterResponse;
import com.example.MOCKsProject.entity.loginregister.Role;
import com.example.MOCKsProject.entity.loginregister.User;
import com.example.MOCKsProject.repository.loginregister.UserRepository;
import com.example.MOCKsProject.exception.loginregister.InvalidCredentialsException;
import jakarta.transaction.Transactional;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final JwtService jwt;

    @Autowired
    public AuthService(UserRepository userRepository, JwtService jwt) {
        this.userRepository = userRepository;
        this.jwt = jwt;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest registerRequest){

        User u = new User();

        u.setFullName(registerRequest.fullName());
        u.setEmail(registerRequest.email());
        u.setPasswordHash(BCrypt.hashpw(registerRequest.password(), BCrypt.gensalt()));
        u.setRole(registerRequest.role() == null ? Role.USER : registerRequest.role());
        u.setLocation(registerRequest.location());
        u.setLatitude(registerRequest.latitude());
        u.setLongitude(registerRequest.longitude());

        User savedUser = userRepository.save(u);

        return new RegisterResponse(savedUser.getId(), savedUser.getFullName(), savedUser.getEmail());
    }

    @Transactional
    public AuthResponse login(AuthRequest req) {
        var u = userRepository.findByEmail(req.email())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid credentials"));

        if(!BCrypt.checkpw(req.password(), u.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        return new AuthResponse(jwt.generateToken(u));
    }
}
