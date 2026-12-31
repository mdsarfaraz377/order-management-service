package com.sarfarazcodes.paymentservice.controller;

import com.sarfarazcodes.paymentservice.dto.PaymentRequest;
import com.sarfarazcodes.paymentservice.dto.PaymentResponse;
import com.sarfarazcodes.paymentservice.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody PaymentRequest request){
        PaymentResponse response = paymentService.createPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<PaymentResponse>> getPaymentsByOrderId(@PathVariable Long orderId){
        List<PaymentResponse> responses = paymentService.getPaymentByOrderId(orderId);
        return ResponseEntity.ok(responses);
    }
}
