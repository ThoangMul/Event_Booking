package com.example.MOCKsProject.event.servicetest;

import com.example.MOCKsProject.dto.event.EventRequest;
import com.example.MOCKsProject.dto.event.EventResponse;
import com.example.MOCKsProject.entity.Event;
import com.example.MOCKsProject.exception.ResourceNotFoundException;
import com.example.MOCKsProject.mapper.EventMapper;
import com.example.MOCKsProject.repository.EventRepository;
import com.example.MOCKsProject.service.EventService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @InjectMocks
    private EventService eventService;

    private Event event;
    private EventRequest eventRequest;
    private EventResponse eventResponse;

    @BeforeEach
    void setUp() {
        event = new Event();
        event.setId(1L);
        event.setTitle("Concert");
        event.setDateTime(LocalDateTime.of(2025, 1, 1, 19, 0));
        event.setLocation("Tokyo");
        event.setPrice(BigDecimal.valueOf(1000.0));
        event.setDescription("Live music");
        event.setImageUrl("img.jpg");

        eventRequest = new EventRequest();
        eventRequest.setTitle("Concert");
        eventRequest.setDate(LocalDateTime.of(2025, 1, 1, 19, 0));
        eventRequest.setLocation("Tokyo");
        eventRequest.setPrice(BigDecimal.valueOf(1000.0));
        eventRequest.setDescription("Live music");
        eventRequest.setUrl("img.jpg");

        eventResponse = new EventResponse(
                1L,
                "Concert",
                eventRequest.getDate(),
                "Tokyo",
                BigDecimal.valueOf(1000.0),
                "Live music",
                "img.jpg"
        );
    }

    // -------- createNewEvent --------
    @Test
    void createNewEvent_returnsResponse() {
        try (MockedStatic<EventMapper> mockedMapper = mockStatic(EventMapper.class)) {
            mockedMapper.when(() -> EventMapper.toEntity(eventRequest)).thenReturn(event);
            mockedMapper.when(() -> EventMapper.toDTO(event)).thenReturn(eventResponse);

            when(eventRepository.save(event)).thenReturn(event);

            EventResponse result = eventService.createNewEvent(eventRequest);

            assertThat(result.getId()).isEqualTo(1L);
            assertThat(result.getTitle()).isEqualTo("Concert");

            verify(eventRepository).save(event);
        }
    }

    // -------- deleteEvent --------
    @Test
    void deleteEvent_success() {
        when(eventRepository.existsById(1L)).thenReturn(true);

        eventService.deleteEventById(1L);

        verify(eventRepository).deleteById(1L);
    }

    @Test
    void deleteEvent_notFound_throwsException() {
        when(eventRepository.existsById(1L)).thenReturn(false);

        assertThatThrownBy(() -> eventService.deleteEventById(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Event not found");

        verify(eventRepository, never()).deleteById(anyLong());
    }

    // -------- updateEvent --------
    @Test
    void updateEvent_success() {
        try (MockedStatic<EventMapper> mockedMapper = mockStatic(EventMapper.class)) {
            when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
            when(eventRepository.save(any(Event.class))).thenReturn(event);
            mockedMapper.when(() -> EventMapper.toDTO(event)).thenReturn(eventResponse);

            EventResponse result = eventService.updateEventById(1L, eventRequest);

            assertThat(result.getId()).isEqualTo(1L);
            assertThat(result.getTitle()).isEqualTo("Concert");

            verify(eventRepository).save(event);
        }
    }

    @Test
    void updateEvent_notFound_throwsException() {
        when(eventRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> eventService.updateEventById(1L, eventRequest))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Event not found");

        verify(eventRepository, never()).save(any());
    }

    // -------- getEvent --------
    @Test
    void getEvent_success() {
        try (MockedStatic<EventMapper> mockedMapper = mockStatic(EventMapper.class)) {
            when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
            mockedMapper.when(() -> EventMapper.toDTO(event)).thenReturn(eventResponse);

            EventResponse result = eventService.getEventById(1L);

            assertThat(result.getId()).isEqualTo(1L);
            assertThat(result.getTitle()).isEqualTo("Concert");

            verify(eventRepository).findById(1L);
        }
    }

    @Test
    void getEvent_notFound_throwsException() {
        when(eventRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> eventService.getEventById(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Event not found");
    }
}
