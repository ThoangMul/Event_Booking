package com.example.MOCKsProject.dto.booking;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class BookingRequest {
    private Long eventId;
    private Integer quantity;

}
