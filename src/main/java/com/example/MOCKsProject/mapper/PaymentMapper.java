package com.example.MOCKsProject.mapper;

import com.example.MOCKsProject.dto.payment.PaymentRequest;
import com.example.MOCKsProject.dto.payment.PaymentResponse;
import com.example.MOCKsProject.entity.payment.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
@Component
public interface PaymentMapper {

    // Entity -> PaymentResponse
    @Mapping(target = "paymentId", source = "id")
    @Mapping(target = "bookingId", source = "booking.id")
    @Mapping(target = "amount", source = "amount")
    @Mapping(target = "status", source = "status")
    PaymentResponse toResponse(Payment payment);

    // PaymentRequest -> Entity
    @Mapping(target = "booking.id", source = "bookingId")
    Payment toEntity(PaymentRequest paymentRequest);
}
