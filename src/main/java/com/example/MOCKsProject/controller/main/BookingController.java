package com.example.MOCKsProject.controller.main;

import com.example.MOCKsProject.dto.booking.BookingRequest;
import com.example.MOCKsProject.dto.booking.BookingResponse;
import com.example.MOCKsProject.service.main.BookingService;
import com.example.MOCKsProject.service.main.JwtService;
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
    private final JwtService jwtService;

    public BookingController(BookingService bookingService, JwtService jwtService) {
        this.bookingService = bookingService;
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createBooking(
            @RequestBody @Valid BookingRequest request,
            @RequestHeader("Authorization") String authHeader) {

        // get token from header
        //String token = authHeader.substring(7);
        String token = authHeader.replace("Bearer ", "");
        Long userId = jwtService.extractUserId(token);

        BookingResponse response = bookingService.createBooking(userId, request);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("success", true);
        body.put("message", "Booking successful");
        body.put("data", response);

        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

}
