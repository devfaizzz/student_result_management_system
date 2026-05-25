package com.student.resultmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Student Result Management System.
 * This Spring Boot application manages student records and their results
 * using MVC architecture with Thymeleaf for server-side rendering.
 */
@SpringBootApplication
public class StudentResultManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentResultManagementApplication.class, args);
    }
}
