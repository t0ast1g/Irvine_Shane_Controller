package com.irvinese.irvine_shane_controller;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service("stripe")
public class StripePaymentService implements PaymentService {
    @Override
    public void processPayment(double amount){
        System.out.println("Stripe Payment");
        System.out.println("Amount:" + amount);
    }
}