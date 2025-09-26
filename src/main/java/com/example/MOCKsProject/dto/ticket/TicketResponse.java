package com.example.MOCKsProject.dto.ticket;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TicketResponse {
    private Long ticketId;
    private EventSummary event;
    private Integer quantity;
    private String status;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class EventSummary {
        private Long id;
        private String title;
        private LocalDateTime dateTime;
        private String location;
    }
}
