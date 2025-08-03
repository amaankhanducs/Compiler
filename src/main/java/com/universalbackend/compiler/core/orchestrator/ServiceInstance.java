package com.universalbackend.compiler.core.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Service Instance Model
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceInstance {
    private String instanceId;
    private String serviceName;
    private String version;
    private String status;
    private String url;
    private Integer port;
    private String namespace;
    private Integer replicas;
    private Map<String, Object> metadata;
    private LocalDateTime startTime;
}
