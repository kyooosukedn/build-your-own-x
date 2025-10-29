package com.designpatterns.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application
 * Design Patterns Task Manager - Demonstrating Gang of Four Patterns
 */
@SpringBootApplication
public class TaskManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskManagerApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("Design Patterns Task Manager API is running!");
        System.out.println("API: http://localhost:8080/api/tasks");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("==============================================\n");
    }
}
