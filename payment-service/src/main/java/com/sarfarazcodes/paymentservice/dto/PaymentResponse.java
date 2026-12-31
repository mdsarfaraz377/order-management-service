package com.sarfarazcodes.paymentservice.dto;

import com.sarfarazcodes.paymentservice.enums.PaymentMethod;
import com.sarfarazcodes.paymentservice.enums.PaymentStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(
         Long id,
         Long orderId,
         Long userId,
         BigDecimal amount,
         PaymentMethod paymentMethod,
         PaymentStatus paymentStatus,
         LocalDateTime createdAt
) {
}
