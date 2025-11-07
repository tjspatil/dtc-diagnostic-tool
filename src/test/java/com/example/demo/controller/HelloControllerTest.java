package com.example.demo.controller;

import com.example.demo.service.GreetingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class HelloControllerTest {

    @Autowired
    private HelloController helloController;

    @Autowired
    private GreetingService greetingService;

    @Test
    void testControllerLoads() {
        assertNotNull(helloController);
        assertNotNull(greetingService);
    }

    @Test
    void testServiceIntegration() {
        String result = greetingService.getGreeting("John");
        assertEquals("Greetings from Spring Service, John!", result);
    }

    @Test
    void testWelcomeMessage() {
        String result = greetingService.getWelcomeMessage();
        assertEquals("Welcome to our Spring Framework Demo Application!", result);
    }
}