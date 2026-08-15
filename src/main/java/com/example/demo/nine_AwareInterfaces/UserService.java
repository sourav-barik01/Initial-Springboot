package com.example.demo.nine_AwareInterfaces;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class UserService implements BeanNameAware, ApplicationContextAware {      // 1) BeanNameAware, ApplicationContextAware is an Aware Interface
    public UserService(){
        System.out.println("UserService Constructor Called");
    }

    @Override
    public void setBeanName(String name){
        System.out.println("Bean Name is "+name);       // 2) Gives o/p as -> Bean Name is userService -> Spring calls this method automatically bcz of BeanNameAware -> known as callback methods
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext){
        System.out.println("Application Context Name is "+applicationContext);
    }

    @PostConstruct
    public void userExecuteBeforeMethodAutomatically(){
        System.out.println("Executed Before Method Call Automatically");
    }

    public String getBeanNameNew(){                            // 3)
        return "userBeanNew";
    }

    @PreDestroy
    public void userExecuteBeforeBeanDestroyAutomatically(){
        System.out.println("Executed Before Bean Destroy");
    }

    // Before @PostConstruct(Initializing Bean -> init Method -> @PostConstruct) were used.
    // Same Before @PreDestroy(Disposable Bean, init Destroy Method, @PreDestroy) were used.
    // But in current meta of springboot @PostConstuct & @PreDestroy are widely used. So just keep the knowledge of it
    // Watch Video #7
}
