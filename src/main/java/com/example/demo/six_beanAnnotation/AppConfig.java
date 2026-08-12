package com.example.demo.six_beanAnnotation;

import com.example.demo.six_beanAnnotation.paymentService.PaymentService;
import com.example.demo.six_beanAnnotation.paymentService.PaymentServiceViaCard;
import com.example.demo.six_beanAnnotation.paymentService.PaymentServiceViaUPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
//@ComponentScan("com.example.demo.Component_ComponentScan_Autowired_Annotations")  --> Since we are using @Beans
public class AppConfig {
    @Bean
    public PaymentService createCardPaymentViaBean() {
        return new PaymentServiceViaCard();
    }

    @Bean
    @Primary
    public PaymentService createUpiPaymentViaBean() {
        return new PaymentServiceViaUPI();
    }

    @Bean
    public OrderService createOrderServiceViaBean(PaymentService payment) {
        return new OrderService(payment);
    }
}
