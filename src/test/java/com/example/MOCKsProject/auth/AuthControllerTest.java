package com.example.MOCKsProject.auth;

import com.example.MOCKsProject.controller.AuthController;
import com.example.MOCKsProject.dto.login.LoginRequest;
import com.example.MOCKsProject.dto.register.RegisterRequest;
import com.example.MOCKsProject.dto.register.RegisterResponse;
import com.example.MOCKsProject.dto.token.TokenResponse;
import com.example.MOCKsProject.exception.GlobalExceptionHandler;
import com.example.MOCKsProject.exception.InvalidCredentialsException;
import com.example.MOCKsProject.security.JwtAuthenticationFilter;
import com.example.MOCKsProject.security.SecurityConfig;
import com.example.MOCKsProject.service.AuthService;
import com.example.MOCKsProject.service.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = AuthController.class)
@Import({SecurityConfig.class, GlobalExceptionHandler.class})
@AutoConfigureMockMvc(addFilters = true)
class AuthControllerTest {

    private static final String API = "/api/auth";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // Mock các dependency
    @MockitoBean
    private AuthService authService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private com.example.MOCKsProject.exception.CustomAuthenticationEntryPoint customAuthenticationEntryPoint;

    @MockitoBean
    private com.example.MOCKsProject.exception.CustomAccessDeniedHandler customAccessDeniedHandler;


    @BeforeEach
    void setupFilterPassThrough() throws Exception {
        doAnswer(invocation -> {
            var request = invocation.getArgument(0, jakarta.servlet.http.HttpServletRequest.class);
            var response = invocation.getArgument(1, jakarta.servlet.http.HttpServletResponse.class);
            var chain = invocation.getArgument(2, jakarta.servlet.FilterChain.class);
            chain.doFilter(request, response);
            return null;
        }).when(jwtAuthenticationFilter).doFilter(any(), any(), any());
    }

    @Test
    @DisplayName("POST /api/auth/register — returns 201 when valid request")
    void register_returns201_whenValid() throws Exception {
        // Arrange
        RegisterRequest request =
                new RegisterRequest("Nguyen Van A", "a@example.com", "Password123");

        RegisterResponse response =
                new RegisterResponse(1L, "Nguyen Van A", "a@example.com");

        when(authService.register(any(RegisterRequest.class))).thenReturn(response);

        // Act + Assert
        mockMvc.perform(post(API + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.data.userId").value(1L))
                .andExpect(jsonPath("$.data.fullName").value("Nguyen Van A"))
                .andExpect(jsonPath("$.data.email").value("a@example.com"));


        verify(authService).register(any(RegisterRequest.class));
        verifyNoMoreInteractions(authService);
    }


    @Test
    @DisplayName("POST /api/auth/register — returns 422 when validation fails")
    void register_returns422_whenInvalid() throws Exception {
        // Arrange
        RegisterRequest invalid = new RegisterRequest("", "bad-email", "123");

        // Act + Assert
        mockMvc.perform(post(API + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Validation failed"));

        verifyNoInteractions(authService);
    }

    @Test
    @DisplayName("POST /api/auth/login — returns 200 with accessToken when valid")
    void login_returns200_whenValid() throws Exception {
        LoginRequest request = new LoginRequest("a@example.com", "Password123");
        TokenResponse response = new TokenResponse("jwt-token-xyz", "2025-09-21T00:06:57");

        when(authService.login(eq("a@example.com"), eq("Password123")))
                .thenReturn(response);

        mockMvc.perform(post(API + "/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Login successful"))
                .andExpect(jsonPath("$.data.accessToken").value("jwt-token-xyz"))
                .andExpect(jsonPath("$.data.expire").value("2025-09-21T00:06:57"));

        verify(authService).login(eq("a@example.com"), eq("Password123"));
        verifyNoMoreInteractions(authService);
    }

    @Test
    @DisplayName("POST /api/auth/login — returns 401 when credentials invalid")
    void login_returns401_whenInvalid() throws Exception {
        LoginRequest request = new LoginRequest("a@example.com", "wrongPass");

        when(authService.login(eq("a@example.com"), eq("wrongPass")))
                .thenThrow(new InvalidCredentialsException());

        mockMvc.perform(post(API + "/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Invalid email or password"));

        verify(authService).login(eq("a@example.com"), eq("wrongPass"));
        verifyNoMoreInteractions(authService);
    }

    @Test
    @DisplayName("POST /api/auth/login — returns 422 when validation fails")
    void login_returns422_whenInvalidInput() throws Exception {
        LoginRequest invalid = new LoginRequest("", "");

        mockMvc.perform(post(API + "/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors[0].field").value("email"))
                .andExpect(jsonPath("$.errors[0].message").value("Email is required"))
                .andExpect(jsonPath("$.errors[1].field").value("password"))
                .andExpect(jsonPath("$.errors[1].message").value("Password is required"));

        verifyNoInteractions(authService);
    }

}
