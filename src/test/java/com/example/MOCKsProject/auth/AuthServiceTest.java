package com.example.MOCKsProject.auth;

import com.example.MOCKsProject.dto.register.RegisterRequest;
import com.example.MOCKsProject.dto.register.RegisterResponse;
import com.example.MOCKsProject.dto.token.TokenResponse;
import com.example.MOCKsProject.entity.Role;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.repository.UserRepository;
import com.example.MOCKsProject.service.AuthService;
import com.example.MOCKsProject.service.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.Instant;
import java.util.Date;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepo;

    @Mock
    private PasswordEncoder encoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    private User user;
    private RegisterRequest registerRequest;

    @BeforeEach
    void setUp() {
        registerRequest = new RegisterRequest("Ngoc Han", "han@example.com", "12345678");
        user = new User();
        user.setId(1L);
        user.setFullName("Ngoc Han");
        user.setEmail("han@example.com");
        user.setPassword("encoded-pass");
        user.setRole(Role.USER);
    }

    // REGISTER
    @Test
    @DisplayName("register: successful when email does not exist")
    void register_success() {
        when(userRepo.findByEmail(registerRequest.getEmail())).thenReturn(Optional.empty());
        when(encoder.encode(registerRequest.getPassword())).thenReturn("encoded-pass");
        when(userRepo.save(any(User.class))).thenReturn(user);

        RegisterResponse response = authService.register(registerRequest);

        assertThat(response).isNotNull();
        assertThat(response.getUserId()).isEqualTo(1L);
        assertThat(response.getFullName()).isEqualTo("Ngoc Han");
        assertThat(response.getEmail()).isEqualTo("han@example.com");

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepo).save(userCaptor.capture());
        User savedUser = userCaptor.getValue();
        assertThat(savedUser.getPassword()).isEqualTo("encoded-pass");
        assertThat(savedUser.getRole()).isEqualTo(Role.USER);
    }

    @Test
    @DisplayName("register: throw error when email already exists")
    void register_emailAlreadyExists() {
        when(userRepo.findByEmail(registerRequest.getEmail())).thenReturn(Optional.of(user));

        assertThatThrownBy(() -> authService.register(registerRequest))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Email is already registered");

        verify(userRepo, never()).save(any(User.class));
    }

    // LOGIN
    @Test
    @DisplayName("Login: successful when email & password are valid")
    void login_success() {
        when(userRepo.findByEmail("han@example.com")).thenReturn(Optional.of(user));
        when(encoder.matches("12345678", "encoded-pass")).thenReturn(true);
        when(jwtService.generateToken(user)).thenReturn("mocked-jwt-token");

        Instant expireInstant = Instant.now().plusSeconds(3600);
        Date expireDate = Date.from(expireInstant);
        when(jwtService.extractExpiration("mocked-jwt-token")).thenReturn(expireDate);

        TokenResponse tokenResponse = authService.login("han@example.com", "12345678");

        assertThat(tokenResponse).isNotNull();
        assertThat(tokenResponse.getAccessToken()).isEqualTo("mocked-jwt-token");
        assertThat(tokenResponse.getExpire()).contains("T");

        verify(jwtService).generateToken(user);
        verify(jwtService).extractExpiration("mocked-jwt-token");
    }

    @Test
    @DisplayName("login: throw error when email does not exist")
    void login_invalidEmail() {
        when(userRepo.findByEmail("han@example.com")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authService.login("han@example.com", "12345678"))
                .isInstanceOf(com.example.MOCKsProject.exception.InvalidCredentialsException.class)
                .hasMessage("Invalid email or password");

        verify(encoder, never()).matches(anyString(), anyString());
        verify(jwtService, never()).generateToken(any(User.class));
    }

    @Test
    @DisplayName("login: throw error when password is wrong")
    void login_invalidPassword() {
        when(userRepo.findByEmail("han@example.com")).thenReturn(Optional.of(user));
        when(encoder.matches("wrong-pass", "encoded-pass")).thenReturn(false);

        assertThatThrownBy(() -> authService.login("han@example.com", "wrong-pass"))
                .isInstanceOf(com.example.MOCKsProject.exception.InvalidCredentialsException.class)
                .hasMessage("Invalid email or password");

        verify(jwtService, never()).generateToken(any(User.class));
    }

}
