package com.example.MOCKsProject.dto.booking;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;


public class BookingRequest {
    @NotNull(message = "EventId is required")
    @Min(value = 1, message = "EventId must be greater than 0")
    private Long eventId;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    public BookingRequest(Integer quantity, Long eventId) {
        this.quantity = quantity;
        this.eventId = eventId;
    }

    public BookingRequest() {
    }

    public @NotNull(message = "EventId is required") @Min(value = 1, message = "EventId must be greater than 0") Long getEventId() {
        return eventId;
    }

    public void setEventId(@NotNull(message = "EventId is required") @Min(value = 1, message = "EventId must be greater than 0") Long eventId) {
        this.eventId = eventId;
    }

    public @NotNull(message = "Quantity is required") @Min(value = 1, message = "Quantity must be at least 1") Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(@NotNull(message = "Quantity is required") @Min(value = 1, message = "Quantity must be at least 1") Integer quantity) {
        this.quantity = quantity;
    }
}


