package com.example.demo.four_dependencyInjectionWithInterfaces.paymentService;

public class PaymentServiceViaUPI implements PaymentService{
    @Override
    public void pay(){
        System.out.println("Paid Using UPI");
    }
}
