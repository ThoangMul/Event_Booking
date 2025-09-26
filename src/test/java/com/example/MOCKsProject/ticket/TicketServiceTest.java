package com.example.MOCKsProject.ticket;


import com.example.MOCKsProject.dto.ticket.TicketResponse;
import com.example.MOCKsProject.entity.Event;
import com.example.MOCKsProject.entity.booking.Booking;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.exception.NotFoundException;
import com.example.MOCKsProject.mapper.TicketMapper;
import com.example.MOCKsProject.repository.BookingRepository;
import com.example.MOCKsProject.service.TicketService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TicketServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private TicketMapper ticketMapper;

    @InjectMocks
    private TicketService ticketService;

    private User user;
    private Event event;
    private Booking booking;
    private TicketResponse ticketResponse;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setId(1L);
        user.setEmail("test@example.com");

        event = new Event();
        event.setId(101L);
        event.setTitle("Test Event");
        event.setDateTime(LocalDateTime.now().plusDays(1));
        event.setLocation("HCM");

        booking = new Booking();
        booking.setId(501L);
        booking.setUser(user);
        booking.setEvent(event);
        booking.setQuantity(2);

        ticketResponse = new TicketResponse();
        ticketResponse.setTicketId(1001L);
    }

    @Test
    @DisplayName("Get ticket successfully when user has ticket")
    void testGetTicketsByUser_Success() {
        // Arrange
        when(bookingRepository.findByUserId(1L)).thenReturn(List.of(booking));
        when(ticketMapper.toResponse(booking)).thenReturn(ticketResponse);

        // Act
        List<TicketResponse> result = ticketService.getMyTickets(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1001L, result.get(0).getTicketId());

        //verify
        verify(bookingRepository, times(1)).findByUserId(1L);
    }

    @Test
    @DisplayName("Throw NotFoundException when user does not have ticket")
    void testGetTicketsByUser_NoTickets() {
        // Arrange
        when(bookingRepository.findByUserId(2L)).thenReturn(Collections.emptyList());

        // Assert
        assertThrows(NotFoundException.class, () -> ticketService.getMyTickets(2L));

        //verify
        verify(bookingRepository, times(1)).findByUserId(2L);
    }

}
