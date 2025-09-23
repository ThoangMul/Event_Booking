package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.ticket.TicketResponse;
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

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public ResponseEntity<?> getMyTickets() {
        List<TicketResponse> tickets = ticketService.getMyTickets();

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", true);
        response.put("message", "Tickets fetched successfully");
        response.put("data", tickets);

        return ResponseEntity.ok(response);
    }

}
