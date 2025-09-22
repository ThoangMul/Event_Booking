package com.example.MOCKsProject.controller.eventlist;

import com.example.MOCKsProject.dto.eventlist.EventRequest;
import com.example.MOCKsProject.entity.eventlist.Event;
import com.example.MOCKsProject.exception.loginregister.ResourceNotFoundException;
import com.example.MOCKsProject.service.eventlist.EventService;
import jakarta.validation.Valid;
import org.mapstruct.Mapping;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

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
}