package com.example.industrymanagementsystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.industrymanagementsystem.mapper")
public class IndustryManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(IndustryManagementSystemApplication.class, args);
    }
}
