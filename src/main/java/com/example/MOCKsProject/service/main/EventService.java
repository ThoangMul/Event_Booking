package com.example.MOCKsProject.service.main;

import com.example.MOCKsProject.dto.event.EventRequest;
import com.example.MOCKsProject.dto.event.EventResponse;
import com.example.MOCKsProject.entity.main.Event;
import com.example.MOCKsProject.entity.main.User;
import com.example.MOCKsProject.exception.main.ResourceNotFoundException;
import com.example.MOCKsProject.mapper.main.EventMapper;
import com.example.MOCKsProject.repository.EventRepository;
import com.example.MOCKsProject.repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService {
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public EventService(EventRepository eventRepository, UserRepository userRepository) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }

    public EventResponse createNewEvent(EventRequest eventRequest){
        Event event = EventMapper.toEntity(eventRequest);

        Event eventCreated = eventRepository.save(event);

        return EventMapper.toDTO(eventCreated);
    }

    public void deleteEventById(Long id){
        if(!eventRepository.existsById(id)) {
            throw new ResourceNotFoundException("Event not found");
        }

        eventRepository.deleteById(id);
    }

    public EventResponse updateEventById(Long id, EventRequest eventRequest){
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        event.setTitle(eventRequest.getTitle());
        event.setDateTime(eventRequest.getDate());
        event.setLocation(eventRequest.getLocation());
        event.setPrice(eventRequest.getPrice());
        event.setDescription(eventRequest.getDescription());
        event.setImageUrl(eventRequest.getUrl());

        Event eventUpdated = eventRepository.save(event);

        return EventMapper.toDTO(eventUpdated);
    }

    public EventResponse getEventById(Long id){
        Event  event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        return EventMapper.toDTO(event);
    }

    public List<EventResponse> getAllEvents(String type, String search, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size);

        User userDetails = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = userDetails.getUsername();

        var u = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if(type == null) {
            return eventRepository.findAll(pageable).map(EventMapper::toDTO).stream().collect(Collectors.toList());
        } else {
            if(type.equalsIgnoreCase("upcoming")) {
                return eventRepository.findEventsByWithUpcoming(search, pageable).map(EventMapper::toDTO).stream().collect(Collectors.toList());
            } else if (type.equalsIgnoreCase("popular")) {
                return eventRepository.findEventsByWithPopular(search, pageable).map(EventMapper::toDTO).stream().collect(Collectors.toList());
            } else {
                return eventRepository.findByWithNearby(search, u.getLatitude(), u.getLongitude(), pageable).map(EventMapper::toDTO).stream().collect(Collectors.toList());
            }
        }
    }
}