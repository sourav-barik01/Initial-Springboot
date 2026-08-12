package com.example.demo.six_beanAnnotation.paymentService;

//@Component
// @Primary        // If 2 component have to implement in OrderService than based @Primary will get highest preference
//@Qualifier("card")
public class PaymentServiceViaCard implements PaymentService {
    @Override
    public void pay(){
        System.out.println("Paid Using Card");
    }
}
