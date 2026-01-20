package com.example.examapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExamappApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExamappApplication.class, args);
		System.out.println("Приложение запущено! Доступно на http://localhost:8080");

	}

}
