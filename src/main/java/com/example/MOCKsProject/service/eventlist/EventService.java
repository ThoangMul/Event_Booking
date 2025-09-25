package com.example.MOCKsProject.service.eventlist;

import com.example.MOCKsProject.dto.eventlist.EventRequest;
import com.example.MOCKsProject.dto.eventlist.EventResponse;
import com.example.MOCKsProject.entity.eventlist.Event;
import com.example.MOCKsProject.entity.loginregister.User;
import com.example.MOCKsProject.exception.loginregister.ResourceNotFoundException;
import com.example.MOCKsProject.mapper.EventMapper;
import com.example.MOCKsProject.repository.eventlist.EventRepository;
import com.example.MOCKsProject.repository.loginregister.UserRepository;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EventService {
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public EventService(EventRepository eventRepository, UserRepository userRepository) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }
//    private final GeocodingService geocodingService;


//    public EventService(EventRepository eventRepository, GeocodingService geocodingService) {
//        this.eventRepository = eventRepository;
//        this.geocodingService = geocodingService;
//    }

    public EventResponse createNewEvent(EventRequest eventRequest){
        Event event = EventMapper.toEntity(eventRequest);

        Event eventCreated = eventRepository.save(event);

        return EventMapper.toDTO(eventCreated);
    }

    public void deleteEvent(Long id){
        if(!eventRepository.existsById(id)) {
            throw new ResourceNotFoundException("Event not found");
        }

        eventRepository.deleteById(id);
    }

    public EventResponse updateEvent(Long id, EventRequest eventRequest){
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

    public EventResponse getEvent(Long id){
        Event  event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        return EventMapper.toDTO(event);
    }

    public List<EventResponse> getEvent(String type, String search, int page, int size) {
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