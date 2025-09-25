package com.irvinese.irvine_shane_controller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class IrvineShaneControllerApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(IrvineShaneControllerApplication.class, args);
      var orderService = context.getBean(OrderService.class);
      var orderservice2 = context.getBean(OrderService.class);
       // var orderService = new OrderService(new StripePaymentService());
        orderService.placeOrder();
      //  orderservice2.placeOrder();
    }

}
