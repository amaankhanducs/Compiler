package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Response model for system statistics
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Response containing system-wide statistics")
public class SystemStatsResponse {
    @Schema(description = "Total number of services")
    private Integer totalServices;
    
    @Schema(description = "Number of active services")
    private Integer activeServices;
    
    @Schema(description = "Total number of replicas")
    private Integer totalReplicas;
    
    @Schema(description = "System uptime")
    private String systemUptime;
    
    @Schema(description = "Number of compilations today")
    private Integer compilationsToday;
    
    @Schema(description = "Number of deployments today")
    private Integer deploymentsToday;
    
    @Schema(description = "Average compilation time")
    private String averageCompilationTime;
    
    @Schema(description = "Statistics timestamp")
    private LocalDateTime timestamp;
}
