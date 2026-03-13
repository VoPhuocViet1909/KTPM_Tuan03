package com.example.demofactorymethodlogistics.controller;

import com.example.demofactorymethodlogistics.service.LogisticsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/deliver")
public class LogisticsController {
    private final LogisticsService logisticsService;

    public LogisticsController(LogisticsService logisticsService) {
        this.logisticsService = logisticsService;
    }

    @GetMapping
    public String deliver(@RequestParam String type) {
        return logisticsService.executeDelivery(type);
    }
}