package com.azha.firstapp;

import org.springframework.boot.SpringApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstAppApplication {
	
	 private static final Logger logger = LoggerFactory.getLogger(FirstAppApplication.class);


	public static void main(String[] args) {
		SpringApplication.run(FirstAppApplication.class, args);		
		logger.info("🚀 Hey Ashim your Application started successfully!");
	}

}
