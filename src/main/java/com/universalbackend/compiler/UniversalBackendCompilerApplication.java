package com.universalbackend.compiler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Universal Backend Compiler & Runtime System
 * 
 * This application enables users to define backend business logic and API behavior 
 * using a high-level, domain-specific declarative language. It automatically generates 
 * optimized Spring Boot microservices, compiles them dynamically, and deploys them 
 * with zero downtime.
 * 
 * Key Features:
 * - DSL parsing using ANTLR
 * - Dynamic Spring Boot code generation
 * - Hot-swapping microservice modules
 * - A/B testing and runtime rollback
 * - Docker/Kubernetes integration
 * - Real-time monitoring and telemetry
 * 
 * @author Your Name
 * @version 1.0.0
 */
@SpringBootApplication
@EnableCaching
@EnableAsync
@EnableScheduling
public class UniversalBackendCompilerApplication {

    public static void main(String[] args) {
        System.out.println("🚀 Starting Universal Backend Compiler & Runtime System...");
        SpringApplication.run(UniversalBackendCompilerApplication.class, args);
        System.out.println("✅ Universal Backend Compiler System is now running!");
    }
}
