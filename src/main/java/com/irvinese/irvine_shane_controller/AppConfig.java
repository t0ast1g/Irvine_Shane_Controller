package com.irvinese.irvine_shane_controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AppConfig {

    @Value("${payment.gateway}") // reads from application.properties/yml
    private String paymentGateway;

    @Bean
    @Primary
    public PaymentService stripe() {
        return new StripePaymentService();
    }

    @Bean
    public PaymentService paypal() {
        return new PayPalPaymentService();
    }

    @Bean
    public OrderService orderService() {
        if ("paypal".equalsIgnoreCase(paymentGateway)) {
            return new OrderService(paypal());
        }
        if ("stripe".equalsIgnoreCase(paymentGateway)) {
            return new OrderService(stripe()); // fixed: use stripe()
        }
        throw new RuntimeException("Unknown payment gateway: " + paymentGateway);
    }
}