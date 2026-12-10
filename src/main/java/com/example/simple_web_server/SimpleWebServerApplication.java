
package com.example.simple_web_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SimpleWebServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimpleWebServerApplication.class, args);
	}

	@GetMapping("/")
	public String home() {
		return "Welcome to my Java Spring Boot Web Server!";
	}

	@GetMapping("/hello")
	public String hello() {
		return "Hello, Spring Boot!";
	}
}
