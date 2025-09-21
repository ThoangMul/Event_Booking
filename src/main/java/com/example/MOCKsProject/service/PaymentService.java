package com.example.MOCKsProject.service;

import com.example.MOCKsProject.dto.payment.PaymentRequest;
import com.example.MOCKsProject.dto.payment.PaymentResponse;
import com.example.MOCKsProject.entity.booking.Booking;
import com.example.MOCKsProject.entity.booking.BookingStatus;
import com.example.MOCKsProject.entity.payment.Payment;
import com.example.MOCKsProject.entity.payment.PaymentStatus;
import com.example.MOCKsProject.exception.BadRequestException;
import com.example.MOCKsProject.exception.NotFoundException;
import com.example.MOCKsProject.mapper.PaymentMapper;
import com.example.MOCKsProject.repository.BookingRepository;
import com.example.MOCKsProject.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final PaymentMapper paymentMapper;

    public PaymentService(PaymentRepository paymentRepository,
                          BookingRepository bookingRepository,
                          PaymentMapper paymentMapper) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
        this.paymentMapper = paymentMapper;
    }

    public PaymentResponse processPayment(PaymentRequest request) {
        // Validate bookingId
        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new NotFoundException("Booking not found"));

        //Check Booking already paid
        if (booking.getStatus() == BookingStatus.PAID) {
            System.out.println("Booking status is already PAID");
            throw new BadRequestException("Booking already paid");
        }


        // Check payment in booking
        Optional<Payment> existingPayment = paymentRepository.findByBookingId(request.getBookingId());
        if (existingPayment.isPresent()) {
            System.out.println("Existing payment found: " + existingPayment.get());
            throw new BadRequestException("Booking already paid");
        }

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(booking.getTotalPrice());
        payment.setStatus(PaymentStatus.PAID); // Thanh toán thành công

        Payment savedPayment = paymentRepository.save(payment);

        //Update BookingStatus.PAID
        booking.setStatus(BookingStatus.PAID);
        bookingRepository.save(booking);

        return paymentMapper.toResponse(savedPayment);
    }
}



