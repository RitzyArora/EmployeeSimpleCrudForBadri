package com.example.ConsumerJms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.annotation.EnableJms;

@SpringBootApplication
@EnableJms
public class ConsumerJmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConsumerJmsApplication.class, args);
	}

}
