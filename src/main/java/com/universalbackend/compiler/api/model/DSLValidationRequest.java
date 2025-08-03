package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;

/**
 * Request model for validating DSL code
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Request for validating DSL code syntax and semantics")
public class DSLValidationRequest {
    @NotBlank(message = "DSL code is required")
    @Schema(description = "DSL code to validate", required = true)
    private String dslCode;
}
