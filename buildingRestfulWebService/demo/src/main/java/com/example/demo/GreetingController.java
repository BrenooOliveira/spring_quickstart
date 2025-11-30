package com.example.demo;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class GreetingController {
    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();

        @GetMapping("/greeting") //  ensures that HTTP GET requests to /greeting are mapped to the greeting() method.
        public Greeting greeting(
            @RequestParam(value = "name",defaultValue = "World") String name,
            @RequestParam(value="test",defaultValue="test") String test
        ) {
            return new Greeting(counter.incrementAndGet(), String.format(template, name), String.format(test));
        }
    }
