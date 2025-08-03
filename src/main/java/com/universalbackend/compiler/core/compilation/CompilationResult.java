package com.universalbackend.compiler.core.compilation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Compilation Result Model
 * 
 * Represents the result of a compilation operation, including
 * success/failure status, errors, warnings, and compiled artifacts.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompilationResult {
    
    private boolean success;
    private String message;
    private LocalDateTime timestamp;
    private long compilationTimeMs;
    
    // Compilation artifacts
    private String jarFilePath;
    private byte[] compiledBytes;
    
    // Diagnostic information
    @Builder.Default
    private List<String> errors = new ArrayList<>();
    
    @Builder.Default
    private List<String> warnings = new ArrayList<>();
    
    @Builder.Default
    private List<String> info = new ArrayList<>();
    
    // Metadata
    private String serviceName;
    private String version;
    private int totalClasses;
    private long jarSizeBytes;
    
    public static CompilationResult success(String message) {
        return CompilationResult.builder()
                .success(true)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
    
    public static CompilationResult failure(String message) {
        return CompilationResult.builder()
                .success(false)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
    
    public CompilationResult withErrors(List<String> errors) {
        this.errors = errors != null ? new ArrayList<>(errors) : new ArrayList<>();
        return this;
    }
    
    public CompilationResult withWarnings(List<String> warnings) {
        this.warnings = warnings != null ? new ArrayList<>(warnings) : new ArrayList<>();
        return this;
    }
    
    public CompilationResult withCompiledBytes(byte[] bytes) {
        this.compiledBytes = bytes;
        return this;
    }
    
    public boolean hasErrors() {
        return errors != null && !errors.isEmpty();
    }
    
    public boolean hasWarnings() {
        return warnings != null && !warnings.isEmpty();
    }
    
    public int getErrorCount() {
        return errors != null ? errors.size() : 0;
    }
    
    public int getWarningCount() {
        return warnings != null ? warnings.size() : 0;
    }
    
    public String getSummary() {
        if (success) {
            return String.format("✅ Compilation successful (%d warnings)", getWarningCount());
        } else {
            return String.format("❌ Compilation failed (%d errors, %d warnings)", 
                               getErrorCount(), getWarningCount());
        }
    }
}
