package com.example.MOCKsProject.reminder;

import com.example.MOCKsProject.controller.ReminderController;
import com.example.MOCKsProject.dto.reminder.ReminderRequest;
import com.example.MOCKsProject.dto.reminder.ReminderResponse;
import com.example.MOCKsProject.exception.NotFoundException;
import com.example.MOCKsProject.security.JwtAuthenticationFilter;
import com.example.MOCKsProject.security.SecurityConfig;
import com.example.MOCKsProject.service.JwtService;
import com.example.MOCKsProject.service.ReminderService;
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

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = ReminderController.class)
@Import(SecurityConfig.class)
@AutoConfigureMockMvc(addFilters = true)
class ReminderControllerTest {

    private static final String API = "/api/users/reminders";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ReminderService reminderService;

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
    @DisplayName("PUT /api/reminders — returns 200 when update reminder success & ROLE_USER")
    @org.springframework.security.test.context.support.WithMockUser(roles = {"USER"})
    void updateReminder_returns200_whenValid() throws Exception {
        ReminderRequest request = new ReminderRequest(true);
        ReminderResponse response = new ReminderResponse(true);

        when(reminderService.updateReminder(anyLong(), any(ReminderRequest.class)))
                .thenReturn(response);

        mockMvc.perform(put(API)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("Authorization", "Bearer dummy-token"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.eventReminder").value(true));

        verify(reminderService).updateReminder(anyLong(), any(ReminderRequest.class));
    }

    @Test
    @DisplayName("PUT /api/reminders — returns 404 when user not found")
    @org.springframework.security.test.context.support.WithMockUser(roles = {"USER"})
    void updateReminder_returns404_whenUserNotFound() throws Exception {
        ReminderRequest request = new ReminderRequest(true);

        when(reminderService.updateReminder(anyLong(), any(ReminderRequest.class)))
                .thenThrow(new NotFoundException("User not found"));

        mockMvc.perform(put(API)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("Authorization", "Bearer dummy-token"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("User not found"));

        verify(reminderService).updateReminder(anyLong(), any(ReminderRequest.class));
    }
}
