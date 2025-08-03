package com.universalbackend.compiler.core.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Service Health Report Model
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceHealthReport {
    private String serviceId;
    private String status;
    private Map<String, Object> metrics;
    private LocalDateTime lastCheck;
    private String version;
    private boolean isHealthy;
}
