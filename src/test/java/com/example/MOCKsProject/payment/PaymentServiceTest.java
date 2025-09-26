package com.example.MOCKsProject.payment;

import com.example.MOCKsProject.dto.payment.PaymentRequest;
import com.example.MOCKsProject.dto.payment.PaymentResponse;

import com.example.MOCKsProject.entity.booking.Booking;
import com.example.MOCKsProject.entity.payment.Payment;
import com.example.MOCKsProject.entity.payment.PaymentStatus;
import com.example.MOCKsProject.exception.NotFoundException;
import com.example.MOCKsProject.mapper.PaymentMapper;
import com.example.MOCKsProject.repository.BookingRepository;
import com.example.MOCKsProject.repository.PaymentRepository;
import com.example.MOCKsProject.service.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock private PaymentRepository paymentRepository;
    @Mock private BookingRepository bookingRepository;
    @Mock private PaymentMapper paymentMapper;

    @InjectMocks
    private PaymentService paymentService;

    private Booking mockBooking;
    private Payment mockPayment;
    private PaymentRequest paymentRequest;
    private PaymentResponse paymentResponse;

    @BeforeEach
    void setUp() {
        mockBooking = new Booking();
        mockBooking.setId(501L);
        mockBooking.setQuantity(2);
        mockBooking.setTotalPrice(BigDecimal.valueOf(400));

        paymentRequest = new PaymentRequest();
        paymentRequest.setBookingId(501L);
        paymentRequest.setCardNumber("1234567890123456");
        paymentRequest.setExpiry("12/25");
        paymentRequest.setCvv("123");

        mockPayment = new Payment();
        mockPayment.setId(1001L);
        mockPayment.setBooking(mockBooking);
        mockPayment.setAmount(BigDecimal.valueOf(400));
        mockPayment.setStatus(PaymentStatus.PAID);

        paymentResponse = new PaymentResponse();
        paymentResponse.setPaymentId(1001L);
        paymentResponse.setBookingId(501L);
        paymentResponse.setAmount(BigDecimal.valueOf(400));
        paymentResponse.setStatus("PAID");
    }

    @Test
    @DisplayName("processPayment: Return PaymentResponse when data is valid")
    void processPayment_returnsResponse_whenValid() {
        // Arrange
        when(bookingRepository.findById(501L)).thenReturn(Optional.of(mockBooking));
        when(paymentRepository.findByBookingId(501L)).thenReturn(Optional.empty()); // 👈 rất quan trọng
        when(paymentRepository.save(any(Payment.class))).thenReturn(mockPayment);
        when(paymentMapper.toResponse(mockPayment)).thenReturn(paymentResponse);

        // Act
        PaymentResponse actual = paymentService.processPayment(paymentRequest);

        // Assert
        assertThat(actual.getPaymentId()).isEqualTo(1001L);
        assertThat(actual.getStatus()).isEqualTo("PAID");

        // Verify
        verify(bookingRepository).findById(501L);
        verify(paymentRepository).findByBookingId(501L);
        verify(paymentRepository).save(any(Payment.class));
        verify(bookingRepository).save(mockBooking);
        verify(paymentMapper).toResponse(mockPayment);

        verifyNoMoreInteractions(bookingRepository, paymentRepository, paymentMapper);
    }



    @Test
    @DisplayName("createPayment: throw NotFoundException when booking does not exist")
    void createPayment_throwsNotFound_whenBookingMissing() {
        // Arrange
        when(bookingRepository.findById(501L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> paymentService.processPayment(paymentRequest))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Booking not found");

        verify(bookingRepository).findById(501L);
        verifyNoMoreInteractions(bookingRepository, paymentRepository, paymentMapper);
    }
}
