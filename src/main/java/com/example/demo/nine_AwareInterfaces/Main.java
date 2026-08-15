package com.example.demo.nine_AwareInterfaces;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        UserService user = context.getBean(UserService.class);
        //user.setBeanName("userBean2");                              // 4) This only print in screen userBean2 means set. The name of the bean is unchanged bcz it is a callback method
        System.out.println(user.getBeanNameNew());

        context.close();
    }
}
