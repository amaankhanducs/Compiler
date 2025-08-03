package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Summary information about a deployed service
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Summary information about a deployed service")
public class ServiceSummary {
    @Schema(description = "Unique instance identifier")
    private String instanceId;
    
    @Schema(description = "Service name")
    private String serviceName;
    
    @Schema(description = "Service version")
    private String version;
    
    @Schema(description = "Current status")
    private String status;
    
    @Schema(description = "Service access URL")
    private String url;
    
    @Schema(description = "Number of replicas")
    private Integer replicas;
    
    @Schema(description = "Service start time")
    private LocalDateTime startTime;
}
