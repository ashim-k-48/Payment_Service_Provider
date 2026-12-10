package com.azha.firstapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class MyController {

	  @GetMapping("/hello")
	    public String hello() {
	        return "Hello, Ashim! 🚀 Your Spring Boot app is running!";
	    }
}
