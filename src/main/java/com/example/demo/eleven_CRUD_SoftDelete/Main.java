package com.example.demo.eleven_CRUD_SoftDelete;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})     --> DataSourceAutoConfiguration means no connection of Database till now so run project without it
@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
        System.out.println("Starting Project w Soft Delete");
    }
}
