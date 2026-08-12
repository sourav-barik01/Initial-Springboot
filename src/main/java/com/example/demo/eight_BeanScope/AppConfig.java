package com.example.demo.eight_BeanScope;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {
//    Here, 2 OrderService obj is made even though i have written singleton in OrderService. Why ? Bcz initialized by force by ourself + Bean obj is created per bean definition and not by rules that only 1 obj will be there in whole IOC Container only.
//    Suppose, i have written OrderService order = new OrderService(). Here i am making obj exceptionally and more obj will come in IOC Container.
//    @Bean
//    public OrderService getOrder1(){
//        return new OrderService();
//    }
//
//    @Bean
//    public OrderService getOrder2(){
//        return new OrderService();
//    }
}
