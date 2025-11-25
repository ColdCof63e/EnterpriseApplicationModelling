package com.example.demo;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyRestController {

    @Autowired
    Environment environment;

    @GetMapping("/")
    public String health() {
        return "This is port 9090"
        		+ "Date: "+ LocalDate.now();
    }

    @GetMapping("/backend")
    public String backend() {

        String serverPort = environment.getProperty("local.server.port");
        return "Localhost PORT: " + serverPort
        		+ "\nDate: "+ LocalDate.now();
    }
}
