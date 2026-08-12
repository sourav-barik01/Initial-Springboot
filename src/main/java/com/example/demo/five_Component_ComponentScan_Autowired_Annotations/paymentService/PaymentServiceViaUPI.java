package com.example.demo.five_Component_ComponentScan_Autowired_Annotations.paymentService;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("upi")   // Another way to be mark as priority by giving name to class and call it in OrderService
public class PaymentServiceViaUPI implements PaymentService {
    @Override
    public void pay(){
        System.out.println("Paid Using UPI");
    }
}
