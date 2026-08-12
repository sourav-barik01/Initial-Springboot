package com.example.demo.six_beanAnnotation;


import com.example.demo.six_beanAnnotation.paymentService.PaymentService;

//@Component  --> Will be handled by @Bean
public class OrderService {
    private PaymentService payment;

    public OrderService(PaymentService payment) {
        this.payment = payment;
    }

    public void placeOrder() {
        payment.pay();
        System.out.println("Order Placed Using IOC Container");
    }
}
