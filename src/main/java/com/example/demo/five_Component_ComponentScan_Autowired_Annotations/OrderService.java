package com.example.demo.five_Component_ComponentScan_Autowired_Annotations;

import com.example.demo.five_Component_ComponentScan_Autowired_Annotations.paymentService.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService payment;

    @Autowired    // Helps in wiring of OrderService <-> PaymentService
    public OrderService(@Qualifier("card") PaymentService payment) {
        this.payment = payment;
    }

    public void placeOrder() {
        payment.pay();
        System.out.println("Order Placed Using IOC Container");
    }
}
