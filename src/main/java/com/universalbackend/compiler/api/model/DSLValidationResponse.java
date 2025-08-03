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
 * Response model for DSL validation results
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Response containing DSL validation results")
public class DSLValidationResponse {
    @Schema(description = "Whether the DSL is valid")
    private boolean valid;
    
    @Schema(description = "Validation message")
    private String message;
    
    @Schema(description = "List of validation errors")
    private List<String> errors;
    
    @Schema(description = "List of validation warnings")
    private List<String> warnings;
    
    @Schema(description = "Validation timestamp")
    private LocalDateTime timestamp;
}
