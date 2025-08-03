package com.universalbackend.compiler.core.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Deployment Result Model
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeploymentResult {
    private boolean success;
    private String message;
    private String serviceUrl;
    private ServiceInstance serviceInstance;
    private com.universalbackend.compiler.core.compilation.CompilationResult compilationResult;
    private LocalDateTime deploymentTime;
    
    public static DeploymentResult success(String message) {
        return DeploymentResult.builder()
                .success(true)
                .message(message)
                .deploymentTime(LocalDateTime.now())
                .build();
    }
    
    public static DeploymentResult failure(String message) {
        return DeploymentResult.builder()
                .success(false)
                .message(message)
                .deploymentTime(LocalDateTime.now())
                .build();
    }
    
    public DeploymentResult withCompilationResult(com.universalbackend.compiler.core.compilation.CompilationResult result) {
        this.compilationResult = result;
        return this;
    }
    
    // Additional accessor method
    public boolean isSuccess() {
        return success;
    }
}
