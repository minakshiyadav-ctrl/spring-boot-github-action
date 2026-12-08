package com.example.demo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {

    private final GreetingService greetingService = new GreetingService();

    @Test
    void shouldCreateGreetingForProvidedName() {
        String result = greetingService.createGreeting("Minakshi");

        assertEquals("Hello, Minakshi! Welcome to Spring Boot.", result);
    }

    @Test
    void shouldCreateGreetingForDeveloper() {
        String result = greetingService.createGreeting("Developer");

        assertEquals("Hello, Developer! Welcome to Spring Boot.", result);
    }
}
