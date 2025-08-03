package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Response model for service health information
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Response containing service health information")
public class ServiceHealthResponse {
    @Schema(description = "Unique service identifier")
    private String serviceId;
    
    @Schema(description = "Current service status")
    private String status;
    
    @Schema(description = "Service version")
    private String version;
    
    @Schema(description = "Whether the service is healthy")
    private boolean isHealthy;
    
    @Schema(description = "Performance and health metrics")
    private Map<String, Object> metrics;
    
    @Schema(description = "Last health check timestamp")
    private LocalDateTime lastCheck;
}
