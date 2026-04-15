package com.flm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class DepartmentServicePractice1Application {

	public static void main(String[] args) {
		SpringApplication.run(DepartmentServicePractice1Application.class, args);
	}

}
