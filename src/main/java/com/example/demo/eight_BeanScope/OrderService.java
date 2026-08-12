package com.example.demo.eight_BeanScope;

import org.springframework.stereotype.Component;

@Component
//@Scope("prototype")    --> By-default it is at Singleton(Eager Initialization) instead of Prototype(Lazy Initialization)
//Singleton -> makes obj even if this class is not dependent or required.
//Prototype -> makes obj iff class is dependent or required.
public class OrderService {
    public OrderService(){
        System.out.println("Order-Service Created");    // -> In case of Singleton, print 1 time cuz one obj creation whereas in case of Prototype, print 2 times cur one for order1 & order2 in Main
    }

    public void createOrder(){
        System.out.println("Order Placed");
    }
}
