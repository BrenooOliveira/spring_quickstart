package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController // tells Spring that this code describes an endpoint that should be made available over the web. 
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@GetMapping("/hello") // tells Spring to use our hello() method to answer requests that get sent to the http://localhost:8080/hello
	public String hello(@RequestParam(value="name", defaultValue = "world") String name){ // expect a name value in the request
		return String.format("Hello %s!", name);
	}
}
