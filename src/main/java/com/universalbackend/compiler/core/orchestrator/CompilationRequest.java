package com.universalbackend.compiler.core.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Request model for compilation operations
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompilationRequest {
    private String name;
    private String dslCode;
    private String createdBy;
    private DeploymentConfig deploymentConfig;
    private Map<String, Object> metadata;
    private LocalDateTime requestTime;
}
