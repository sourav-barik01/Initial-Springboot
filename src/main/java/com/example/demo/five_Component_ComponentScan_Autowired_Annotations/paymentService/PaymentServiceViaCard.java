package com.example.demo.five_Component_ComponentScan_Autowired_Annotations.paymentService;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
// @Primary        // If 2 component have to implement in OrderService than based @Primary will get highest preference
@Qualifier("card")
public class PaymentServiceViaCard implements PaymentService {
    @Override
    public void pay(){
        System.out.println("Paid Using Card");
    }
}
