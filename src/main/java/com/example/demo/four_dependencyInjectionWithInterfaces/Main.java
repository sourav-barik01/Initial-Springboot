package com.example.demo.four_dependencyInjectionWithInterfaces;

import com.example.demo.four_dependencyInjectionWithInterfaces.paymentService.PaymentService;
import com.example.demo.four_dependencyInjectionWithInterfaces.paymentService.PaymentServiceViaUPI;

public class Main {
    public static void main(String[] args) {
        PaymentService payment = new PaymentServiceViaUPI();
        OrderService order = new OrderService(payment);
        order.placeOrder();
    }
}
