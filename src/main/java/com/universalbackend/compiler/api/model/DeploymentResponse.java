package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Response model for deployment operations
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Response for deployment operations")
public class DeploymentResponse {
    @Schema(description = "Whether the deployment was successful")
    private boolean success;
    
    @Schema(description = "Response message")
    private String message;
    
    @Schema(description = "URL where the service can be accessed")
    private String serviceUrl;
    
    @Schema(description = "When the deployment completed")
    private LocalDateTime timestamp;
    
    public static DeploymentResponse failure(String message) {
        return DeploymentResponse.builder()
                .success(false)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
