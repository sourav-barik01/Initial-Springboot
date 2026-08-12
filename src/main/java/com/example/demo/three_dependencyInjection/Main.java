package com.example.demo.three_dependencyInjection;

public class Main {
    public static void main(String[] args) {
        PaymentService payment = new PaymentService();
        OrderService order = new OrderService(payment);
        order.placeOrder();
    }
}
