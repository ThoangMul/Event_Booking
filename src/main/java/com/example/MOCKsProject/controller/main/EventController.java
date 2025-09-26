package com.example.MOCKsProject.controller.main;

import com.example.MOCKsProject.dto.event.EventRequest;
import com.example.MOCKsProject.exception.main.ValidationException;
import com.example.MOCKsProject.exception.main.ResourceNotFoundException;
import com.example.MOCKsProject.service.main.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping(value = "/api/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<?> addEvent(@Valid @RequestBody EventRequest req){
        Map<String, Object> response = new LinkedHashMap<>();

        response.put("success", true);
        response.put("message", "Event created successfully");
        response.put("data", eventService.createNewEvent(req));

        return new ResponseEntity<>(response,  HttpStatus.CREATED);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable Long id){
        if(id == null ||  id <= 0){
            throw new ResourceNotFoundException("Event not found");
        }

        eventService.deleteEventById(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable Long id,@Valid @RequestBody EventRequest req){
        if(id == null ||  id <= 0){
            throw new ResourceNotFoundException("Event not found");
        }

        Map<String, Object> response = new LinkedHashMap<>();

        response.put("success", true);
        response.put("message", "Event updated successfully");
        response.put("data", eventService.updateEventById(id, req));

        return new ResponseEntity<>(response,  HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getEvent(@PathVariable Long id){
        if(id == null ||  id <= 0){
            throw new ResourceNotFoundException("Event not found");
        }

        Map<String, Object> response = new LinkedHashMap<>();

        response.put("success", true);
        response.put("message", "Event detail fetched successfully");
        response.put("data", eventService.getEventById(id));

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAllEvents(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        List<Map<String, String>> errors = new ArrayList<>();

        if(type != null && !type.toUpperCase().equals("POPULAR") && !type.toUpperCase().equals("UPCOMING") && !type.toUpperCase().equals("NEARBY")){
            Map<String, String> error = new HashMap<>();

            error.put("field", "type");
            error.put("message", "Invalid type value");

            errors.add(error);
        }

        if(page < 1) {
            Map<String, String> error = new HashMap<>();

            error.put("field", "page");
            error.put("message", "Page must be a positive integer");

            errors.add(error);
        }

        if(size < 1) {
            Map<String, String> error = new HashMap<>();

            error.put("field", "size");
            error.put("message", "Size must be a positive integer");

            errors.add(error);
        }

        if(!errors.isEmpty()){
            throw new ValidationException(errors);
        }

        Map<String, Object> response = new LinkedHashMap<>();

        response.put("success", true);
        response.put("message", "Events fetched successfully");
        response.put("data", eventService.getAllEvents(type, search, page, size));

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}