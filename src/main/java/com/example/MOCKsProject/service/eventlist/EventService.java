package com.example.MOCKsProject.service.eventlist;

import com.example.MOCKsProject.dto.eventlist.EventRequest;
import com.example.MOCKsProject.dto.eventlist.EventResponse;
import com.example.MOCKsProject.entity.eventlist.Event;
import com.example.MOCKsProject.exception.loginregister.ResourceNotFoundException;
import com.example.MOCKsProject.mapper.EventMapper;
import com.example.MOCKsProject.repository.eventlist.EventRepository;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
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

    public void deleteEvent(Integer id){
        if(!eventRepository.existsById(id)) {
            throw new ResourceNotFoundException("Event not found");
        }

        eventRepository.deleteById(id);
    }

    public EventResponse updateEvent(Integer id, EventRequest eventRequest){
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

    public EventResponse getEvent(Integer id){
        Event  event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        return EventMapper.toDTO(event);
    }

    public Page<EventResponse> getEvent(String type, String search, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size);

        return eventRepository.findByWithUpcomming(search, pageable).map(event -> EventMapper.toDTO(event));
    }
}