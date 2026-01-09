package com.pro.mockito.service;

import com.pro.mockito.model.Payment;
import com.pro.mockito.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentGateway paymentGateway;
    private final PaymentRepository paymentRepository;
    private final EmailService emailService;

    public Payment processPayment(Payment payment) {
        if (payment.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        // Process payment through gateway
        boolean success = paymentGateway.processPayment(
                payment.getCardNumber(),
                payment.getAmount()
        );

        if (success) {
            payment.setStatus("SUCCESS");
            emailService.sendWelcomeEmail("Payment successful: $" + payment.getAmount());
        } else {
            payment.setStatus("FAILED");
            emailService.sendWelcomeEmail("Payment failed");
        }

        return paymentRepository.save(payment);
    }

    public void refundPayment(Long paymentId) {
        // Implementation...
    }
}
