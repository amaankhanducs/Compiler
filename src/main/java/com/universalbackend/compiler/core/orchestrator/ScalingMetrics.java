package com.universalbackend.compiler.core.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Scaling Metrics Model
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScalingMetrics {
    private double cpuUtilization;
    private double memoryUtilization;
    private long requestsPerSecond;
    private double responseTime;
    private int activeConnections;
}
