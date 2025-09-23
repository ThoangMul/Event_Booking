package com.example.MOCKsProject.service;

import com.example.MOCKsProject.dto.ticket.TicketResponse;
import com.example.MOCKsProject.entity.booking.Booking;
import com.example.MOCKsProject.exception.NotFoundException;
import com.example.MOCKsProject.mapper.TicketMapper;
import com.example.MOCKsProject.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketService {

    private final BookingRepository bookingRepository;
    private final TicketMapper ticketMapper;

    public TicketService(BookingRepository bookingRepository, TicketMapper ticketMapper) {
        this.bookingRepository = bookingRepository;
        this.ticketMapper = ticketMapper;
    }

    public List<TicketResponse> getMyTickets() {
        //Fake userId
        Long userId = 1L;

        List<Booking> bookings = bookingRepository.findByUserId(userId);

        if (bookings.isEmpty()) {
            throw new NotFoundException("No tickets found for this user");
        }

        return bookings.stream()
                .map(ticketMapper::toResponse)
                .collect(Collectors.toList());
    }
}
