package com.example.greeting_app.service;

import com.example.greeting_app.config.GreetingProperties;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    private final GreetingProperties greetingProperties;

    public GreetingService(GreetingProperties greetingProperties) {
        this.greetingProperties = greetingProperties;
    }

    public String getGreeting() {
        return "Hello, " + greetingProperties.getName();
    }
}
