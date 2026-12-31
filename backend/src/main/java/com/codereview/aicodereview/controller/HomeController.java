package com.codereview.aicodereview.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
            "application", "AI Code Review Assistant",
            "status", "Running Successfully",
            "message", "Welcome! The backend API is live.",
            "technology", "Spring Boot",
            "version", "1.0"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "UP",
            "message", "AI Code Review Assistant backend is running."
        );
    }
}