package com.klu.api_gateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<?> home() {
        return ResponseEntity.ok(Map.of(
                "service", "SwiftDispatch Logistics API Gateway",
                "status", "UP",
                "project", "PS013 - Real-Time Logistics Telemetry & Courier Tracking Platform",
                "health", "/actuator/health",
                "routes", "/actuator/gateway/routes"
        ));
    }
}
