package com.example.warehouse.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // here's the enterence of api
public class HealthController {

    @GetMapping("/api/health") //當有人執行 'GET /api/health'時要去執行 health()
    public Map<String, String> health() { //Map是指回傳的格式 key是string value也是string

        return Map.of(
            "status", "UP",
            "service", "warehouse-backend"
        );
    }
}