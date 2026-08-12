package com.example.demo.eight_BeanScope;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService order1 = context.getBean(OrderService.class);
        OrderService order2 = context.getBean(OrderService.class);

        System.out.println(order1 == order2);       // -> True, bcz pointing on same obj and IOC Container makes single obj and this is known as Bean Scope -> Singleton whereas in case of -> Prototype it makes everytime a new obj of the same class

    }
}
