package com.pro.mockito.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data

@NoArgsConstructor
public class Payment {
    private Long id;
    private Double amount;
    private String cardNumber;
    private String customerEmail;
    private String status;

    public Payment(Double amount,String cardNumber,String customerEmail){
        this.amount = amount;
        this.cardNumber = cardNumber;
        this.customerEmail = customerEmail;
        this.status = "PENDING";
    }

}
