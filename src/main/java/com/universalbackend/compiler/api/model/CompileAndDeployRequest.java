package com.universalbackend.compiler.api.model;

import com.universalbackend.compiler.core.orchestrator.DeploymentConfig;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;

/**
 * Request model for compiling and deploying a service
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Request for compiling and deploying a service from DSL")
public class CompileAndDeployRequest {
    @NotBlank(message = "Service name is required")
    @Schema(description = "Name of the service to compile and deploy", required = true)
    private String name;
    
    @NotBlank(message = "DSL code is required")
    @Schema(description = "DSL code defining the service behavior", required = true)
    private String dslCode;
    
    @Schema(description = "Additional deployment options")
    private Map<String, Object> deploymentOptions;
    
    @Schema(description = "Environment to deploy to", defaultValue = "development")
    private String environment = "development";
    
    @Schema(description = "Whether to enable hot-swapping", defaultValue = "false")
    private boolean enableHotSwap = false;
    
    @Schema(description = "User who created this request")
    private String createdBy;
    
    @Schema(description = "Deployment configuration")
    private DeploymentConfig deploymentConfig;
}
