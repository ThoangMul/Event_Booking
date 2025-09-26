package com.example.MOCKsProject.payment;

import com.example.MOCKsProject.controller.PaymentController;
import com.example.MOCKsProject.dto.payment.PaymentRequest;
import com.example.MOCKsProject.dto.payment.PaymentResponse;
import com.example.MOCKsProject.security.JwtAuthenticationFilter;
import com.example.MOCKsProject.security.SecurityConfig;
import com.example.MOCKsProject.service.PaymentService;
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

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = PaymentController.class)
@Import(SecurityConfig.class)
@AutoConfigureMockMvc(addFilters = true)
class PaymentControllerTest {

    private static final String API = "/api/payments";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PaymentService paymentService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockitoBean
    private UserDetailsService userDetailsService;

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
    @DisplayName("POST /api/payments — returns 200 when valid request & ROLE_USER")
    @org.springframework.security.test.context.support.WithMockUser(roles = {"USER"})
    void createPayment_returns200_whenValid() throws Exception {
        PaymentRequest request = new PaymentRequest(501L, "1234567890123456", "12/25", "123");
        PaymentResponse response = new PaymentResponse(1001L, 501L, BigDecimal.valueOf(200), "PAID");

        when(paymentService.processPayment(any(PaymentRequest.class))).thenReturn(response);

        mockMvc.perform(post(API)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("Authorization", "Bearer dummy-token"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.data.paymentId").value(1001))
                .andExpect(jsonPath("$.data.bookingId").value(501))
                .andExpect(jsonPath("$.data.amount").value(200))
                .andExpect(jsonPath("$.data.status").value("PAID"));


        verify(paymentService).processPayment(any(PaymentRequest.class));
    }
}
