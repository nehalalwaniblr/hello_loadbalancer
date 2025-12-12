package com.example.hello_lb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @Autowired
    private Environment environment;
    @GetMapping("/hello")
    public String hello() {
        System.out.println("Hello from server on port: " + environment.getProperty("server.port"));
        return "Response from server on port: " + environment.getProperty("server.port");
    }
}
