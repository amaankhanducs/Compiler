package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Response model for scaling operations
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Response for scaling operations")
public class ScalingResponse {
    @Schema(description = "Whether the scaling was successful")
    private boolean success;
    
    @Schema(description = "Response message")
    private String message;
    
    @Schema(description = "Previous number of replicas")
    private Integer previousReplicas;
    
    @Schema(description = "New number of replicas")
    private Integer newReplicas;
    
    @Schema(description = "Reason for scaling operation")
    private String reason;
    
    @Schema(description = "When the scaling completed")
    private LocalDateTime timestamp;
    
    public static ScalingResponse failure(String message) {
        return ScalingResponse.builder()
                .success(false)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
