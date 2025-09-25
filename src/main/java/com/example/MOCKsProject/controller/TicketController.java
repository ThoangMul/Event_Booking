package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.ticket.TicketResponse;
import com.example.MOCKsProject.service.JwtService;
import com.example.MOCKsProject.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;
    private final JwtService jwtService;  // 👈 thêm JwtService

    public TicketController(TicketService ticketService, JwtService jwtService) {
        this.ticketService = ticketService;
        this.jwtService = jwtService;
    }

    @GetMapping
    public ResponseEntity<?> getMyTickets(
            @RequestHeader("Authorization") String authHeader) {

        // Get userId from token
        String token = authHeader.substring(7);
        Long userId = jwtService.extractUserId(token);

        List<TicketResponse> tickets = ticketService.getMyTickets(userId);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", true);
        response.put("message", "Tickets fetched successfully");
        response.put("data", tickets);

        return ResponseEntity.ok(response);
    }
}

