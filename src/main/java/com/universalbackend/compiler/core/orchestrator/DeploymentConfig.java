package com.universalbackend.compiler.core.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Deployment Configuration
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeploymentConfig {
    private Strategy strategy;
    private String environment;
    private Integer replicas;
    private String namespace;
    private Boolean enableABTesting;
    private Integer trafficSplitPercentage;
    private Map<String, String> environmentVariables;
    
    public enum Strategy {
        ROLLING, BLUE_GREEN, CANARY
    }
}
