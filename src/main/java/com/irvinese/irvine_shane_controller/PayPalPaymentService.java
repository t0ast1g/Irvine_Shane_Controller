package com.irvinese.irvine_shane_controller;

import org.springframework.stereotype.Service;

//@Service("paypal")
public class PayPalPaymentService implements PaymentService {
    @Override
    public void processPayment(double amount){
        System.out.println("PayPal Payment");
        System.out.println("Amount:" + amount);
    }
}
