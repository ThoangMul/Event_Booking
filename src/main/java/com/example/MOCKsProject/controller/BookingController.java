package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.booking.BookingRequest;
import com.example.MOCKsProject.dto.booking.BookingResponse;
import com.example.MOCKsProject.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createBooking(
            @RequestBody @Valid BookingRequest request) {

        // Fake userId
        Long userId = 1L;

        BookingResponse response = bookingService.createBooking(userId, request);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("success", true);
        body.put("message", "Booking successful");
        body.put("data", response);

        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

}
