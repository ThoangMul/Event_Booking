package com.example.MOCKsProject.dto.payment;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PaymentRequest {
    @NotNull(message = "BookingId is required")
    private Long bookingId;

    @NotNull(message = "Card number is required")
    @Pattern(regexp = "\\d{16}", message = "Invalid card number")
    private String cardNumber;

    @NotNull(message = "Expiry date is required")
    @Pattern(regexp = "^(0[1-9]|1[0-2])/([0-9]{2})$", message = "Invalid expiry format")
    private String expiry;

    @NotNull(message = "CVV is required")
    @Pattern(regexp = "\\d{3,4}", message = "Invalid CVV")
    private String cvv;
}
