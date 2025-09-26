package com.example.MOCKsProject.event.controllertest;


import com.example.MOCKsProject.dto.event.EventResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.test.context.support.WithMockUser;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class EventGetControllerTest extends BaseEventControllerTest {

    private EventResponse buildResponse(Long id) {
        return new EventResponse(
                id,
                "Sample Event",
                LocalDateTime.now().plusDays(1),
                "Tokyo",
                BigDecimal.valueOf(1000),
                "Test event",
                "https://example.com/img.png"
        );
    }

    // GET TESTS

    @Test
    @DisplayName("GET /api/events/{id} - USER can view")
    @WithMockUser(roles = "USER")
    void getEvent_User_Success() throws Exception {
        EventResponse response = buildResponse(1L);

        Mockito.when(eventService.getEventById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/events/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Event detail fetched successfully"))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    @DisplayName("GET /api/events/{id} - ADMIN can also view")
    @WithMockUser(roles = "ADMIN")
    void getEvent_Admin_Success() throws Exception {
        EventResponse response = buildResponse(2L);

        Mockito.when(eventService.getEventById(2L)).thenReturn(response);

        mockMvc.perform(get("/api/events/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Event detail fetched successfully"))
                .andExpect(jsonPath("$.data.id").value(2));
    }
}

