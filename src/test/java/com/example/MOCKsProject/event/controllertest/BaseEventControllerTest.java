package com.example.MOCKsProject.event.controllertest;

import com.example.MOCKsProject.controller.EventController;
import com.example.MOCKsProject.repository.UserRepository;
import com.example.MOCKsProject.service.EventService;
import com.example.MOCKsProject.service.JwtService;
import com.example.MOCKsProject.service.JpaUserDetailsService;
import com.example.MOCKsProject.security.JwtAuthenticationFilter;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;

@WebMvcTest(EventController.class)
public abstract class BaseEventControllerTest {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    @MockitoBean
    protected EventService eventService;

    @MockitoBean
    protected JwtService jwtService;

    @MockitoBean
    protected UserRepository userRepository;

    @MockitoBean
    protected JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockitoBean
    protected JpaUserDetailsService jpaUserDetailsService;

    @MockitoBean
    protected com.example.MOCKsProject.exception.CustomAuthenticationEntryPoint customAuthenticationEntryPoint;

    @MockitoBean
    protected com.example.MOCKsProject.exception.CustomAccessDeniedHandler customAccessDeniedHandler;

    @BeforeEach
    void setupSecurityFilterPassThrough() throws Exception {
        doAnswer(invocation -> {
            var request = invocation.getArgument(0, jakarta.servlet.http.HttpServletRequest.class);
            var response = invocation.getArgument(1, jakarta.servlet.http.HttpServletResponse.class);
            var chain = invocation.getArgument(2, jakarta.servlet.FilterChain.class);
            chain.doFilter(request, response);
            return null;
        }).when(jwtAuthenticationFilter).doFilter(any(), any(), any());
    }
}
