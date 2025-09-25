package com.example.MOCKsProject.event.servicetest;

import com.example.MOCKsProject.dto.eventmanagement.EventRequest;
import com.example.MOCKsProject.dto.eventmanagement.EventResponse;
import com.example.MOCKsProject.entity.eventmanagement.Event;
import com.example.MOCKsProject.exception.loginregister.ResourceNotFoundException;
import com.example.MOCKsProject.mapper.EventMapper;
import com.example.MOCKsProject.repository.eventmanagement.EventRepository;
import com.example.MOCKsProject.service.eventmanagement.EventService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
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
        event.setPrice(BigDecimal.valueOf(1000.0));  // dùng BigDecimal
        event.setDescription("Live music");
        event.setImageUrl("img.jpg");

        eventRequest = new EventRequest();
        eventRequest.setTitle("Concert");
        eventRequest.setDate(LocalDateTime.of(2025, 1, 1, 19, 0));
        eventRequest.setLocation("Tokyo");
        eventRequest.setPrice(BigDecimal.valueOf(1000.0));
        eventRequest.setDescription("Live music");
        eventRequest.setUrl("img.jpg");

        eventResponse = new EventResponse();
        eventResponse.setId(1L);
        eventResponse.setTitle("Concert");
        eventResponse.setDate(eventRequest.getDate());
        eventResponse.setLocation("Tokyo");
        eventResponse.setPrice(BigDecimal.valueOf(1000.0));
        eventResponse.setDescription("Live music");
        eventResponse.setUrl("img.jpg");
    }

    // -------- createNewEvent --------
    @Test
    void createNewEvent_returnsResponse() {
        try (MockedStatic<EventMapper> mockedMapper = mockStatic(EventMapper.class)) {
            mockedMapper.when(() -> EventMapper.toEntity(eventRequest)).thenReturn(event);
            mockedMapper.when(() -> EventMapper.toDTO(event)).thenReturn(eventResponse);

            when(eventRepository.save(event)).thenReturn(event);

            EventResponse result = eventService.createNewEvent(eventRequest);

            assertThat(result.getId()).isEqualTo(1);
            assertThat(result.getTitle()).isEqualTo("Concert");

            verify(eventRepository).save(event);
        }
    }

    // -------- deleteEvent --------
    @Test
    void deleteEvent_success() {
        when(eventRepository.existsById(1)).thenReturn(true);

        eventService.deleteEvent(1);

        verify(eventRepository).deleteById(1);
    }

    @Test
    void deleteEvent_notFound_throwsException() {
        when(eventRepository.existsById(1)).thenReturn(false);

        assertThatThrownBy(() -> eventService.deleteEvent(1))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Event not found");

        verify(eventRepository, never()).deleteById(anyInt());
    }

    // -------- updateEvent --------
    @Test
    void updateEvent_success() {
        try (MockedStatic<EventMapper> mockedMapper = mockStatic(EventMapper.class)) {
            when(eventRepository.findById(1)).thenReturn(Optional.of(event));
            when(eventRepository.save(any(Event.class))).thenReturn(event);
            mockedMapper.when(() -> EventMapper.toDTO(event)).thenReturn(eventResponse);

            EventResponse result = eventService.updateEvent(1, eventRequest);

            assertThat(result.getId()).isEqualTo(1);
            assertThat(result.getTitle()).isEqualTo("Concert");

            verify(eventRepository).save(event);
        }
    }

    @Test
    void updateEvent_notFound_throwsException() {
        when(eventRepository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> eventService.updateEvent(1, eventRequest))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Event not found");

        verify(eventRepository, never()).save(any());
    }

    // -------- getEvent --------
    @Test
    void getEvent_success() {
        try (MockedStatic<EventMapper> mockedMapper = mockStatic(EventMapper.class)) {
            when(eventRepository.findById(1)).thenReturn(Optional.of(event));
            mockedMapper.when(() -> EventMapper.toDTO(event)).thenReturn(eventResponse);

            EventResponse result = eventService.getEvent(1);

            assertThat(result.getId()).isEqualTo(1);
            assertThat(result.getTitle()).isEqualTo("Concert");

            verify(eventRepository).findById(1);
        }
    }

    @Test
    void getEvent_notFound_throwsException() {
        when(eventRepository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> eventService.getEvent(1))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Event not found");
    }
}

