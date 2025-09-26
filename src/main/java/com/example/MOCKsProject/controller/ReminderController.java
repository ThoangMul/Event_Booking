package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.reminder.ReminderRequest;
import com.example.MOCKsProject.dto.reminder.ReminderResponse;
import com.example.MOCKsProject.service.JwtService;
import com.example.MOCKsProject.service.ReminderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users/reminders")
public class ReminderController {

    private final ReminderService reminderService;
    private final JwtService jwtService;

    public ReminderController(ReminderService reminderService, JwtService jwtService) {
        this.reminderService = reminderService;
        this.jwtService = jwtService;
    }

    @PutMapping
    public ResponseEntity<?> updateReminder(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody @Valid ReminderRequest request) {

        // get userId from token
        String token = authHeader.substring(7);
        Long userId = jwtService.extractUserId(token);

        ReminderResponse responseDto = reminderService.updateReminder(userId, request);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", true);
        response.put("message", "Reminder settings updated successfully");
        response.put("data", responseDto);

        return ResponseEntity.ok(response);
    }
}

