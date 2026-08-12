package com.example.demo.six_beanAnnotation.paymentService;

//@Component
//@Qualifier("upi")   // Another way to be mark as priority by giving name to class and call it in OrderService
public class PaymentServiceViaUPI implements PaymentService {
    @Override
    public void pay(){
        System.out.println("Paid Using UPI");
    }
}
