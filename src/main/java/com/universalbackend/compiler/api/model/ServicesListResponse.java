package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Response model containing list of services
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Response containing list of deployed services")
public class ServicesListResponse {
    @Schema(description = "List of service summaries")
    private List<ServiceSummary> services;
    
    @Schema(description = "Total number of services")
    private Integer totalServices;
    
    @Schema(description = "Response timestamp")
    private LocalDateTime timestamp;
}
