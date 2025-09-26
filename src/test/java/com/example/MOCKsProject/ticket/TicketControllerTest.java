package com.example.MOCKsProject.ticket;

import com.example.MOCKsProject.controller.TicketController;
import com.example.MOCKsProject.dto.ticket.TicketResponse;
import com.example.MOCKsProject.exception.NotFoundException;
import com.example.MOCKsProject.security.JwtAuthenticationFilter;
import com.example.MOCKsProject.security.SecurityConfig;
import com.example.MOCKsProject.service.JwtService;
import com.example.MOCKsProject.service.TicketService;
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

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = TicketController.class)
@Import(SecurityConfig.class)
@AutoConfigureMockMvc(addFilters = true)
class TicketControllerTest {

    private static final String API = "/api/tickets";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TicketService ticketService;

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
    @DisplayName("GET /api/tickets — returns 200 and ticket list when ROLE_USER")
    @org.springframework.security.test.context.support.WithMockUser(roles = {"USER"})
    void getMyTickets_returns200_whenUserHasTickets() throws Exception {
        TicketResponse ticket1 = new TicketResponse(
                1001L,
                new TicketResponse.EventSummary(101L, "Music Concert", LocalDateTime.now().plusDays(1), "HCM"),
                2,
                "PAID"
        );

        when(ticketService.getMyTickets(anyLong())).thenReturn(List.of(ticket1));

        mockMvc.perform(get(API)
                        .header("Authorization", "Bearer dummy-token"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].ticketId").value(1001))
                .andExpect(jsonPath("$.data[0].event.title").value("Music Concert"));

        verify(ticketService).getMyTickets(anyLong());
    }

    @Test
    @DisplayName("GET /api/tickets — returns 404 when user has no tickets")
    @org.springframework.security.test.context.support.WithMockUser(roles = {"USER"})
    void getMyTickets_returns404_whenUserHasNoTickets() throws Exception {
        when(ticketService.getMyTickets(anyLong()))
                .thenThrow(new NotFoundException("No tickets found for this user"));

        mockMvc.perform(get(API)
                        .header("Authorization", "Bearer dummy-token"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("No tickets found for this user"));

        verify(ticketService).getMyTickets(anyLong());
    }

}
