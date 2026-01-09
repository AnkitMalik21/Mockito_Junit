package com.pro.mockito.service;

import org.springframework.stereotype.Repository;

@Repository
public interface PaymentGateway {
    boolean processPayment(String cardNumber, Double amount);
}
