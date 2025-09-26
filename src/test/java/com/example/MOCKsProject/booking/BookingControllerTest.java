package com.example.MOCKsProject.booking;


import com.example.MOCKsProject.controller.BookingController;
import com.example.MOCKsProject.dto.booking.BookingRequest;
import com.example.MOCKsProject.dto.booking.BookingResponse;

import com.example.MOCKsProject.security.JwtAuthenticationFilter;
import com.example.MOCKsProject.security.SecurityConfig;
import com.example.MOCKsProject.service.BookingService;
import com.example.MOCKsProject.service.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = BookingController.class)
@Import(SecurityConfig.class)
@AutoConfigureMockMvc(addFilters = true)
class BookingControllerTest {

    private static final String API = "/api/bookings";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BookingService bookingService;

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
    void setupSecurityFilterPassThrough() throws Exception {
        doAnswer(invocation -> {
            var request = invocation.getArgument(0, jakarta.servlet.http.HttpServletRequest.class);
            var response = invocation.getArgument(1, jakarta.servlet.http.HttpServletResponse.class);
            var chain = invocation.getArgument(2, jakarta.servlet.FilterChain.class);
            chain.doFilter(request, response);
            return null;
        }).when(jwtAuthenticationFilter).doFilter(Mockito.any(), Mockito.any(), Mockito.any());
    }

    @Test
    @DisplayName("POST /api/bookings — returns 201 when valid request & ROLE_USER")
    @org.springframework.security.test.context.support.WithMockUser(roles = {"USER"})
    void createBooking_returns201_whenValid() throws Exception {
        BookingRequest request = new BookingRequest(2, 101L);
        BookingResponse response = new BookingResponse(
                501L,
                new BookingResponse.EventSummary(101L, "Art Exhibition", LocalDateTime.now().plusDays(1), "HCM"),
                2,
                BigDecimal.valueOf(200),
                "PENDING"
        );

        when(bookingService.createBooking(anyLong(), any(BookingRequest.class))).thenReturn(response);


        mockMvc.perform(post(API)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("Authorization", "Bearer dummy-token"))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.data.bookingId").value(501));


        verify(bookingService).createBooking(anyLong(), any(BookingRequest.class));
    }
}
