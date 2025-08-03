package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;

/**
 * Request model for hot-swapping service code
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Request for hot-swapping service code without downtime")
public class HotSwapRequest {
    @NotBlank(message = "New DSL code is required")
    @Schema(description = "New DSL code to replace the current implementation", required = true)
    private String newDslCode;
    
    @Schema(description = "Reason for the hot-swap operation")
    private String reason;
}
