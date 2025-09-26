package com.example.MOCKsProject.booking;

import com.example.MOCKsProject.dto.booking.BookingRequest;
import com.example.MOCKsProject.dto.booking.BookingResponse;
import com.example.MOCKsProject.entity.Event;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.entity.booking.Booking;
import com.example.MOCKsProject.exception.NotFoundException;
import com.example.MOCKsProject.mapper.BookingMapper;
import com.example.MOCKsProject.repository.BookingRepository;
import com.example.MOCKsProject.repository.EventRepository;
import com.example.MOCKsProject.repository.UserRepository;
import com.example.MOCKsProject.service.BookingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class BookingServiceTest {

    @Mock private BookingRepository bookingRepository;
    @Mock private EventRepository eventRepository;
    @Mock private UserRepository userRepository;
    @Mock private BookingMapper bookingMapper;

    @InjectMocks
    private BookingService bookingService;

    private User mockUser;
    private Event mockEvent;
    private Booking mockBooking;
    private BookingRequest bookingRequest;
    private BookingResponse bookingResponse;

    @BeforeEach
    void setUp() {
        mockUser = new User();
        mockUser.setId(1L);
        mockUser.setFullName("Alice");

        mockEvent = new Event();
        mockEvent.setId(100L);
        mockEvent.setTitle("Concert");
        mockEvent.setDateTime(LocalDateTime.now().plusDays(1));
        mockEvent.setLocation("HCM");
        mockEvent.setPrice(BigDecimal.valueOf(200));

        bookingRequest = new BookingRequest();
        bookingRequest.setEventId(100L);
        bookingRequest.setQuantity(2);

        mockBooking = new Booking();
        mockBooking.setId(501L);
        mockBooking.setUser(mockUser);
        mockBooking.setEvent(mockEvent);
        mockBooking.setQuantity(2);

        bookingResponse = new BookingResponse();
        bookingResponse.setBookingId(501L);
        bookingResponse.setQuantity(2);
        bookingResponse.setTotalPrice(BigDecimal.valueOf(400));
    }

    @Test
    @DisplayName("createBooking: Return BookingResponse when data is valid")
    void createBooking_returnsResponse_whenValid() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));
        when(eventRepository.findById(100L)).thenReturn(Optional.of(mockEvent));
        when(bookingMapper.toEntity(bookingRequest)).thenReturn(mockBooking);
        when(bookingRepository.save(any(Booking.class))).thenReturn(mockBooking);
        when(bookingMapper.toResponse(mockBooking)).thenReturn(bookingResponse);


        // Act
        BookingResponse actual = bookingService.createBooking(1L, bookingRequest);

        // Assert
        assertThat(actual.getBookingId()).isEqualTo(501L);
        assertThat(actual.getTotalPrice()).isEqualTo(BigDecimal.valueOf(400));

        verify(userRepository).findById(1L);
        verify(eventRepository).findById(100L);
        verify(bookingRepository).save(any(Booking.class));
        verify(bookingMapper).toResponse(mockBooking);
        verifyNoMoreInteractions(userRepository, eventRepository, bookingRepository, bookingMapper);
    }

    @Test
    @DisplayName("createBooking: throw NotFoundException when user is not found")
    void createBooking_throwsNotFound_whenUserMissing() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> bookingService.createBooking(1L, bookingRequest))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("User not found");

        verify(userRepository).findById(1L);
        verifyNoMoreInteractions(userRepository, eventRepository, bookingRepository, bookingMapper);
    }

    @Test
    @DisplayName("createBooking: throw NotFoundException when event is not found")
    void createBooking_throwsNotFound_whenEventMissing() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));
        when(eventRepository.findById(100L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> bookingService.createBooking(1L, bookingRequest))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Event not found");

        verify(userRepository).findById(1L);
        verify(eventRepository).findById(100L);
        verifyNoMoreInteractions(userRepository, eventRepository, bookingRepository, bookingMapper);
    }
}
