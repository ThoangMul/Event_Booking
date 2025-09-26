package com.example.MOCKsProject.event.controllertest;

import com.example.MOCKsProject.dto.event.EventRequest;
import com.example.MOCKsProject.dto.event.EventResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class EventCrudControllerTest extends BaseEventControllerTest {

    private EventRequest buildRequest() {
        EventRequest request= new EventRequest();
        request.setTitle("Sample Event");
        request.setDate(LocalDateTime.now().plusDays(1));
        request.setLocation("Tokyo");
        request.setPrice(BigDecimal.valueOf(1000));
        request.setDescription("Test event");
        request.setUrl("https://example.com/img.png");
        return request;
    }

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

    // ADMIN

    @Test
    @DisplayName("POST /api/events - ADMIN can create")
    @WithMockUser(roles = "ADMIN")
    void addEvent_Admin_Success() throws Exception {
        EventRequest request = buildRequest();
        EventResponse response = buildResponse(1L);

        Mockito.when(eventService.createNewEvent(any(EventRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/events")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Event created successfully"))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    @DisplayName("PUT /api/events/{id} - ADMIN can update")
    @WithMockUser(roles = "ADMIN")
    void updateEvent_Admin_Success() throws Exception {
        EventRequest request = buildRequest();
        EventResponse response = buildResponse(1L);

        // UPDATE
        Mockito.when(eventService.updateEventById(Mockito.eq(1L), any(EventRequest.class)))
                .thenReturn(response);

        mockMvc.perform(put("/api/events/1")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Event updated successfully"))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    @DisplayName("DELETE /api/events/{id} - ADMIN can delete")
    @WithMockUser(roles = "ADMIN")
    void deleteEvent_Admin_Success() throws Exception {
        doNothing().when(eventService).deleteEventById(1L);

        mockMvc.perform(delete("/api/events/1").with(csrf()))
                .andExpect(status().isNoContent()); // 204
    }

    // USER with EDGE CASE

    @Test
    @DisplayName("POST /api/events - USER forbidden")
    @WithMockUser(roles = "USER")
    void addEvent_User_Forbidden() throws Exception {
        EventRequest request = buildRequest();

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("PUT /api/events/{id} - USER forbidden")
    @WithMockUser(roles = "USER")
    void updateEvent_User_Forbidden() throws Exception {
        EventRequest request = buildRequest();

        mockMvc.perform(put("/api/events/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("DELETE /api/events/{id} - USER forbidden")
    @WithMockUser(roles = "USER")
    void deleteEvent_User_Forbidden() throws Exception {
        mockMvc.perform(delete("/api/events/1"))
                .andExpect(status().isForbidden());
    }
}

