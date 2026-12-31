package com.sarfarazcodes.paymentservice.service;

import com.sarfarazcodes.paymentservice.dto.PaymentRequest;
import com.sarfarazcodes.paymentservice.dto.PaymentResponse;
import com.sarfarazcodes.paymentservice.entity.Payment;
import com.sarfarazcodes.paymentservice.enums.PaymentStatus;
import com.sarfarazcodes.paymentservice.exception.PaymentNotFoundException;
import com.sarfarazcodes.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;

    @Transactional
    public PaymentResponse createPayment(PaymentRequest request){
        Payment payment = new Payment();
        payment.setOrderId(request.orderId());
        payment.setUserId(request.userId());
        payment.setAmount(request.amount());
        payment.setPaymentMethod(request.paymentMethod());
        payment.setPaymentStatus(PaymentStatus.PENDING);
        Payment savedPayment = paymentRepository.save(payment);
        return mapToResponse(savedPayment);
    }

    @Transactional(readOnly = true)
    public PaymentResponse getPaymentById(Long id){
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(()->
                        new PaymentNotFoundException("Payment not found with ID: "+id));
        return mapToResponse(payment);
    }

    @Transactional(readOnly = true)
    public List<PaymentResponse> getPaymentByOrderId(Long orderId){
         return paymentRepository.findByOrderId(orderId)
                 .stream()
                 .map(this::mapToResponse)
                 .toList();
    }

    private PaymentResponse mapToResponse(Payment payment){
        return new PaymentResponse(
                payment.getId(),
                payment.getOrderId(),
                payment.getUserId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getPaymentStatus(),
                payment.getCreateAt()
        );
    }
}
