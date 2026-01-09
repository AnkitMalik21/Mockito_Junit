package com.pro.mockito.service;

import com.pro.mockito.model.Payment;
import com.pro.mockito.repository.PaymentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    @Mock
    private PaymentGateway paymentGateway;

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private PaymentService paymentService;

    private Payment payment;

    @BeforeEach
    void setup(){
        payment = new Payment(100.0,"1234-5678-9012-3456", "john@test.com");
    }

    @Test
    @DisplayName("Should process payment successfully")
    void testProcessPayment_Success(){
        //Arrange
        when(paymentGateway.processPayment(anyString(),anyDouble())).thenReturn(true);
        when(paymentRepository.save(any(Payment.class))).thenReturn(payment);

        //ACT
        Payment result = paymentService.processPayment(payment);

        //ASSERT
        assertEquals("SUCCESS",result.getStatus());
        verify(paymentGateway).processPayment("1234-5678-9012-3456", 100.0);
        verify(paymentRepository).save(payment);
        verify(emailService).sendWelcomeEmail(contains("successful"));
    }

    @Test
    @DisplayName("Should throw exception for invalid amount")
    void testProcessPayment_InvalidAmount(){
        //Arrange
        Payment invalidPayment = new Payment(-50.0,"1234","test@test.com");

        //ACT AND ASSERT
        assertThrows(IllegalArgumentException.class,()->{
            paymentService.processPayment(invalidPayment);
        });

        //verify NO interaction with  external services
        verify(paymentGateway,never()).processPayment(anyString(),anyDouble());
        verify(paymentRepository,never()).save(any());

    }

    //Failure scenario
    @Test
    @DisplayName("Shouls handle payment gateway failure")
    void testProcessPayment_GatewayFailure(){
        //Arrange
        when(paymentGateway.processPayment(anyString(),anyDouble())).thenReturn(false);
        when(paymentRepository.save(any(Payment.class))).thenReturn(payment);

        //ACT
        Payment  result = paymentService.processPayment(payment);

        //ASSERT
        assertEquals("FAILED",result.getStatus());
        verify(emailService).sendWelcomeEmail(contains("failed"));
    }

    // No - interaction scenario
    @Test
    @DisplayName("Should not send email if repository fails")
    void testProcessPayment_RepositoryException(){
        //Arrange
        when(paymentGateway.processPayment(anyString(),anyDouble())).thenReturn(true);
        when(paymentRepository.save(any())).thenThrow(new RuntimeException("Database error"));

        //ACT AND ASSERT
        assertThrows(RuntimeException.class,()->{
            paymentService.processPayment(payment);
        });

        //Email should still be sent (happens before save)
        verify(emailService).sendWelcomeEmail(anyString());
    }
}
