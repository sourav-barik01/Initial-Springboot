package com.example.demo.four_dependencyInjectionWithInterfaces.paymentService;

public class PaymentServiceViaCard implements PaymentService{
    @Override
    public void pay(){
        System.out.println("Paid Using Card");
    }
}
