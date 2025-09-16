package com.example.unit_test_generator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class UnitTestGeneratorApplication {

	public static void main(String[] args) {
		SpringApplication.run(UnitTestGeneratorApplication.class, args);
	}

}
