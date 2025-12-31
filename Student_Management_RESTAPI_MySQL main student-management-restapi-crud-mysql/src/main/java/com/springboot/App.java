package com.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages= {"com.springboot","com.springboot.controller","com.springboot.model","com.springboot.repository","com.springboot.service"})
public class App {
    public static void main(String[] args) {
    	SpringApplication.run(App.class, args);
        System.out.println("Hello World!");
    }
}
