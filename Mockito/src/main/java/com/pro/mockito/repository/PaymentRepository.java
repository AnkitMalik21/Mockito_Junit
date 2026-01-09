package com.pro.mockito.repository;

import com.pro.mockito.model.Payment;

public interface PaymentRepository {
    Payment save(Payment payment);
}
