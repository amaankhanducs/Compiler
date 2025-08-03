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
 * Response model for compilation operations
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Response for compilation operations")
public class CompilationResponse {
    @Schema(description = "Whether the compilation was successful")
    private boolean success;
    
    @Schema(description = "Response message")
    private String message;
    
    @Schema(description = "Unique tracking ID for the compilation request")
    private String trackingId;
    
    @Schema(description = "Current status of the compilation")
    private String status;
    
    @Schema(description = "When the compilation was submitted")
    private LocalDateTime submittedAt;
    
    @Schema(description = "List of validation errors if any")
    private List<String> validationErrors;
    
    public static CompilationResponse validationFailed(List<String> errors) {
        return CompilationResponse.builder()
                .success(false)
                .message("DSL validation failed")
                .validationErrors(errors)
                .submittedAt(LocalDateTime.now())
                .build();
    }
}
