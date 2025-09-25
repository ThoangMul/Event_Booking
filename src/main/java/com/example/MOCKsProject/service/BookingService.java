package com.example.MOCKsProject.service;

import com.example.MOCKsProject.dto.booking.BookingRequest;
import com.example.MOCKsProject.dto.booking.BookingResponse;
import com.example.MOCKsProject.entity.booking.Booking;
import com.example.MOCKsProject.entity.booking.BookingStatus;
import com.example.MOCKsProject.entity.eventlist.Event;
import com.example.MOCKsProject.entity.loginregister.User;
import com.example.MOCKsProject.exception.NotFoundException;
import com.example.MOCKsProject.mapper.BookingMapper;
import com.example.MOCKsProject.repository.BookingRepository;
import com.example.MOCKsProject.repository.eventlist.EventRepository;
import com.example.MOCKsProject.repository.loginregister.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final BookingMapper bookingMapper;

    public BookingService(BookingRepository bookingRepository, EventRepository eventRepository, UserRepository userRepository, BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.bookingMapper = bookingMapper;
    }

    public BookingResponse createBooking(Long userId, BookingRequest request) {
        //Get User
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        // Get event
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new NotFoundException("Event not found"));

        Booking booking = bookingMapper.toEntity(request);
        booking.setUser(user);
        booking.setEvent(event);

        //Calculate total amount
        booking.setTotalPrice(event.getPrice()
                .multiply(BigDecimal.valueOf(request.getQuantity())));

        booking.setStatus(BookingStatus.PENDING);
        Booking saved = bookingRepository.save(booking);

        return bookingMapper.toResponse(saved);
    }
}
