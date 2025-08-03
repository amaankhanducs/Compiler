package com.universalbackend.compiler.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;

/**
 * Request model for rolling back a service to a previous version
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Request for rolling back a service to a previous version")
public class RollbackRequest {
    @NotBlank(message = "Target version is required")
    @Schema(description = "Version to rollback to", required = true)
    private String targetVersion;
    
    @Schema(description = "Reason for the rollback")
    private String reason;
}
