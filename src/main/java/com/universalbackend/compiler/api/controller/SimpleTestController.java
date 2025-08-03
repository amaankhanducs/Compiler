package com.universalbackend.compiler.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Simple Test Controller for endpoint testing
 */
@RestController
@RequestMapping("/api/v1/test")
public class SimpleTestController {

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalServices", 0);
        stats.put("activeServices", 0);
        stats.put("compilationsToday", 42);
        stats.put("deploymentsToday", 38);
        stats.put("timestamp", LocalDateTime.now());
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/services")
    public ResponseEntity<Map<String, Object>> getServices() {
        Map<String, Object> response = new HashMap<>();
        response.put("services", new ArrayList<>());
        response.put("totalServices", 0);
        response.put("timestamp", LocalDateTime.now());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/validate-dsl")
    public ResponseEntity<Map<String, Object>> validateDSL(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("valid", true);
        response.put("message", "DSL validation successful");
        response.put("errors", new ArrayList<>());
        response.put("warnings", new ArrayList<>());
        response.put("timestamp", LocalDateTime.now());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/compile-and-deploy")
    public ResponseEntity<Map<String, Object>> compileAndDeploy(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Compilation started successfully");
        response.put("trackingId", "test-" + System.currentTimeMillis());
        response.put("status", "QUEUED");
        response.put("submittedAt", LocalDateTime.now());
        return ResponseEntity.accepted().body(response);
    }

    @PostMapping("/services/{serviceId}/hot-swap")
    public ResponseEntity<Map<String, Object>> hotSwap(@PathVariable String serviceId, @RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Hot swap initiated for service: " + serviceId);
        response.put("trackingId", "hotswap-" + System.currentTimeMillis());
        response.put("status", "IN_PROGRESS");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/services/{serviceId}/scale")
    public ResponseEntity<Map<String, Object>> scaleService(@PathVariable String serviceId, @RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Scaling operation initiated for service: " + serviceId);
        response.put("previousReplicas", 2);
        response.put("newReplicas", 5);
        response.put("timestamp", LocalDateTime.now());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/services/{serviceId}/rollback")
    public ResponseEntity<Map<String, Object>> rollbackService(@PathVariable String serviceId, @RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Rollback initiated for service: " + serviceId);
        response.put("serviceUrl", "http://localhost:8081/" + serviceId);
        response.put("timestamp", LocalDateTime.now());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/services/{serviceId}/health")
    public ResponseEntity<Map<String, Object>> getServiceHealth(@PathVariable String serviceId) {
        Map<String, Object> response = new HashMap<>();
        response.put("serviceId", serviceId);
        response.put("status", "UP");
        response.put("version", "1.0.0");
        response.put("healthy", true);
        response.put("lastCheck", LocalDateTime.now());
        
        Map<String, Object> metrics = new HashMap<>();
        metrics.put("cpu", 25.5);
        metrics.put("memory", 60.2);
        metrics.put("requests", 150);
        response.put("metrics", metrics);
        
        return ResponseEntity.ok(response);
    }
}
