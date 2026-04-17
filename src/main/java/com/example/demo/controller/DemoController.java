package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }

    @GetMapping("/about")
    public String about() {
        return "This is a Dockerized Spring Boot App";
    }

    @GetMapping("/user/{name}")
    public String user(@PathVariable String name) {
        return "Hello, " + name;
    }

    @GetMapping("/status")
    public String status() {
        return "Application is running!";
    }
}