package com.universalbackend.compiler.core.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Scaling Result Model
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScalingResult {
    private boolean success;
    private String message;
    private int previousReplicas;
    private int newReplicas;
    private String reason;
    
    public static ScalingResult failure(String message) {
        return ScalingResult.builder()
                .success(false)
                .message(message)
                .build();
    }
}
