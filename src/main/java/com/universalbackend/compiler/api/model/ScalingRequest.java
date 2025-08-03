package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;

/**
 * Request model for scaling operations based on metrics
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Request for auto-scaling based on performance metrics")
public class ScalingRequest {
    @NotNull
    @Schema(description = "Current CPU utilization percentage", required = true)
    private Double cpuUtilization;
    
    @Schema(description = "Current memory utilization percentage")
    private Double memoryUtilization;
    
    @Schema(description = "Current requests per second")
    private Long requestsPerSecond;
    
    @Schema(description = "Average response time in milliseconds")
    private Double responseTime;
    
    @Schema(description = "Number of active connections")
    private Integer activeConnections;
}
