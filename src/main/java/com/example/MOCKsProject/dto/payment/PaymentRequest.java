package com.example.MOCKsProject.dto.payment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PaymentRequest {
    private Long bookingId;
    private String cardNumber;
    private String expiry;
    private String cvv;
}
