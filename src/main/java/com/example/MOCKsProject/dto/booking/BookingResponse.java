package com.example.MOCKsProject.dto.booking;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class BookingResponse {
    private Long bookingId;
    private EventSummary event;
    private Integer quantity;
    private BigDecimal totalPrice;
    private String status;


    public static class EventSummary {
        private Long id;
        private String title;
        private LocalDateTime dateTime;
        private String location;

        public EventSummary() {}

        public EventSummary(Long id, String title, LocalDateTime dateTime, String location) {
            this.id = id;
            this.title = title;
            this.dateTime = dateTime;
            this.location = location;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public LocalDateTime getDateTime() {
            return dateTime;
        }

        public void setDateTime(LocalDateTime dateTime) {
            this.dateTime = dateTime;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }
    }

    public BookingResponse() {
    }

    public BookingResponse(Long bookingId, EventSummary event, Integer quantity, BigDecimal totalPrice, String status) {
        this.bookingId = bookingId;
        this.event = event;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public EventSummary getEvent() {
        return event;
    }

    public void setEvent(EventSummary event) {
        this.event = event;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
