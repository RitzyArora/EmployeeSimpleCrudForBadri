package com.example.EmployeeCrudWithDb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class EmployeeCrudWithDbApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeCrudWithDbApplication.class, args);

        System.out.println(new BCryptPasswordEncoder().encode("admin123"));
	}

}
