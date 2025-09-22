package com.example.MOCKsProject.dto.booking;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class BookingResponse {
    private Long bookingId;
    private EventSummary event;
    private Integer quantity;
    private BigDecimal totalPrice;
    //private LocalDateTime createdAt;

    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor
    public static class EventSummary {
        private Long id;
        private String title;
        private LocalDateTime dateTime;
        private String location;
    }
}
