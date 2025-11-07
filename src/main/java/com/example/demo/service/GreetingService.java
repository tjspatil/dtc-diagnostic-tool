package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String getGreeting(String name) {
        return "Greetings from Spring Service, " + name + "!";
    }

    public String getWelcomeMessage() {
        return "Welcome to our Spring Framework Demo Application!";
    }
}