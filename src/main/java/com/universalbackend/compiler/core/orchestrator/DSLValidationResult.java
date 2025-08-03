package com.universalbackend.compiler.core.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DSL Validation Result Model
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DSLValidationResult {
    private boolean valid;
    private String message;
    private List<String> errors;
    private List<String> warnings;
    
    public static DSLValidationResult valid(String message) {
        return DSLValidationResult.builder()
                .valid(true)
                .message(message)
                .build();
    }
    
    public static DSLValidationResult invalid(String message) {
        return DSLValidationResult.builder()
                .valid(false)
                .message(message)
                .build();
    }
    
    public DSLValidationResult withErrors(List<String> errors) {
        this.errors = errors;
        return this;
    }
    
    // Additional accessor methods
    public boolean isValid() {
        return valid;
    }
    
    public List<String> getErrors() {
        return errors;
    }
}
