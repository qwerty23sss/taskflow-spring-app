package com.taskflow.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaskFlowApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskFlowApplication.class, args);
        System.out.println("\n===========================================");
        System.out.println("🚀 TaskFlow запущен!");
        System.out.println("📱 Откройте: http://localhost:8080");
        System.out.println("===========================================\n");
    }
}
