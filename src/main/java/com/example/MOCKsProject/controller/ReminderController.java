package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.reminder.ReminderRequest;
import com.example.MOCKsProject.dto.reminder.ReminderResponse;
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

    public ReminderController(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    @PutMapping
    public ResponseEntity<?> updateReminder(@RequestBody @Valid ReminderRequest request) {
        ReminderResponse responseDto = reminderService.updateReminder(request);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", true);
        response.put("message", "Reminder settings updated successfully");
        response.put("data", responseDto);

        return ResponseEntity.ok(response);
    }
}
