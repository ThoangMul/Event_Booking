package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.payment.PaymentRequest;
import com.example.MOCKsProject.dto.payment.PaymentResponse;
import com.example.MOCKsProject.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> processPayment(
            @RequestBody @Valid PaymentRequest request) {

        PaymentResponse response = paymentService.processPayment(request);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("success", true);
        body.put("message", "Payment successful");
        body.put("data", response);

        return ResponseEntity.status(HttpStatus.OK).body(body);
    }


}
