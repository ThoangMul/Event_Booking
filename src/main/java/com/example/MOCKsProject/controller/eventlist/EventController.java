package com.example.MOCKsProject.controller.eventlist;

import com.example.MOCKsProject.dto.eventlist.EventRequest;
import com.example.MOCKsProject.dto.eventlist.EventResponse;
import com.example.MOCKsProject.exception.ValidationException;
import com.example.MOCKsProject.exception.loginregister.ResourceNotFoundException;
import com.example.MOCKsProject.service.eventlist.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<?> addEvent(@Valid @RequestBody EventRequest req){
        return new ResponseEntity<>(Map.of(
                "success", true,
                "message", "Event created successfully",
                "data", eventService.createNewEvent(req)
        ),  HttpStatus.CREATED);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable Integer id){
        if(id == null ||  id <= 0){
            throw new ResourceNotFoundException("Event not found");
        }

        eventService.deleteEvent(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable Integer id,@Valid @RequestBody EventRequest req){
        if(id == null ||  id <= 0){
            throw new ResourceNotFoundException("Event not found");
        }

        return new ResponseEntity<>(Map.of(
                "success", true,
                "message", "Event created successfully",
                "data", eventService.updateEvent(id, req)
        ),  HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public ResponseEntity<?> getEvent(@PathVariable Integer id){
        if(id == null ||  id <= 0){
            throw new ResourceNotFoundException("Event not found");
        }

        return new ResponseEntity<>(Map.of(
                "success", true,
                "message", "Event detail fetched successfully",
                "data", eventService.getEvent(id)
        ), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAllEvents(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize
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

        if(pageSize < 1) {
            Map<String, String> error = new HashMap<>();

            error.put("field", "size");
            error.put("message", "Size must be a positive integer");

            errors.add(error);
        }

        if(!errors.isEmpty()){
            throw new ValidationException(errors);
        }

        return new ResponseEntity<>(Map.of(
                "success", true,
                "message",  "Events fetched successfully",
                "data", eventService.getEvent(type, search, page, pageSize)
        ), HttpStatus.OK);
    }
}