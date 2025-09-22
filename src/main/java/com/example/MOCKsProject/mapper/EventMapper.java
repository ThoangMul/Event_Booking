package com.example.MOCKsProject.mapper;

import com.example.MOCKsProject.dto.eventlist.EventRequest;
import com.example.MOCKsProject.dto.eventlist.EventResponse;
import com.example.MOCKsProject.entity.eventlist.Event;

public class EventMapper {
    public static EventResponse toDTO(Event event){
        return new EventResponse(event.getId(), event.getTitle(), event.getDateTime(), event.getLocation(), event.getPrice(), event.getDescription(), event.getImageUrl());
    }

    public static Event toEntity(EventRequest eventRequest){
        Event event = new Event();

        event.setTitle(eventRequest.getTitle());
        event.setDateTime(eventRequest.getDate());
        event.setLocation(eventRequest.getLocation());
        event.setPrice(eventRequest.getPrice());
        event.setDescription(eventRequest.getDescription());
        event.setImageUrl(eventRequest.getUrl());

        return event;
    }
}
