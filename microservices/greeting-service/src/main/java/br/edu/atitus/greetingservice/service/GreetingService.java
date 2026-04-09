package br.edu.atitus.greetingservice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    @Value("${greeting-service.greeting}")
    private String greeting;

    @Value("${greeting-service.default-name}")
    private String defaultName;

    public String greet(String name) {

        if (name == null || name.isBlank()) {
            name = defaultName;
        }

        return greeting + " " + name;
    }
}