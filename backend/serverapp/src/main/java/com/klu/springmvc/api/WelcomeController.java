package com.klu.springmvc.api;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/service")
@CrossOrigin(origins = "*")
public class WelcomeController {

    @GetMapping("/greet")
    public String getGreeting() {
        return "Backend is running successfully!";
    }
}