package com.example.demo.four_dependencyInjectionWithInterfaces;

import com.example.demo.four_dependencyInjectionWithInterfaces.paymentService.PaymentService;

public class OrderService {
    private PaymentService payment;
    public OrderService(PaymentService payment){
        this.payment = payment;
    }

    public void placeOrder(){
        payment.pay();
        System.out.println("Order Placed");
    }
}
