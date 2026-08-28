package com.example.demo.ten_CRUD_Application;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

import javax.xml.datatype.DatatypeConfigurationException;

//@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})     --> DataSourceAutoConfiguration means no connection of Database till now so run project without it
@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
        System.out.println("Starting Project");
    }
}
