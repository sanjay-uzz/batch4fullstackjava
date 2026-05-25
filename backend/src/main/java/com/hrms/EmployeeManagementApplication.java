package com.hrms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeManagementApplication.class, args);
        System.out.println("==============================================");
        System.out.println("  Employee Management Application Started!");
        System.out.println("  API Base URL: http://localhost:8080/api");
        System.out.println("  Author: Sanjay J");
        System.out.println("==============================================");
    }
}
