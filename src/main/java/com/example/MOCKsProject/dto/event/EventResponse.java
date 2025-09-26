package com.example.MOCKsProject.dto.event;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class EventResponse {
    private Long id;
    private String title;
    private LocalDateTime date;
    private String location;
    private BigDecimal price;
    private String description;
    private String url;

    public EventResponse(Long id, String title, LocalDateTime date, String location, BigDecimal price, String description, String url) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.location = location;
        this.price = price;
        this.description = description;
        this.url = url;
    }
    public EventResponse() {
    }


    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getUrl() {
        return url;
    }
}
