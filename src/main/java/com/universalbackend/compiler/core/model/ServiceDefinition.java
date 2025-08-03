package com.universalbackend.compiler.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Service Definition Model
 * 
 * Represents a complete microservice definition parsed from DSL.
 * This is the core data structure that drives the entire code generation process.
 * 
 * This demonstrates:
 * - Complex domain modeling
 * - JPA entity relationships
 * - Validation annotations
 * - Builder pattern implementation
 */
@Entity
@Table(name = "service_definitions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceDefinition {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @NotBlank
    @Column(unique = true)
    private String serviceName;
    
    @NotNull
    @Min(1000)
    @Max(65535)
    private Integer port;
    
    private String database;
    
    @Enumerated(EnumType.STRING)
    private ServiceStatus status;
    
    @Column(columnDefinition = "TEXT")
    private String originalDsl;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "serviceDefinition")
    private List<EntityDefinition> entities;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "serviceDefinition")
    private List<ApiEndpoint> endpoints;
    
    @Embedded
    private ScalingConfiguration scaling;
    
    @Embedded
    private DeploymentConfiguration deployment;
    
    @ElementCollection
    @CollectionTable(name = "service_metadata")
    private Map<String, String> metadata;
    
    private Boolean monitoringEnabled;
    
    @Version
    private Long version;
    
    @CreatedDate
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
    
    @NotBlank
    private String createdBy;
    
    // Business logic methods
    
    public boolean isActive() {
        return ServiceStatus.ACTIVE.equals(status);
    }
    
    public boolean requiresScaling() {
        return scaling != null && scaling.isAutoScalingEnabled();
    }
    
    public String getFullServiceName() {
        return String.format("%s-service", serviceName.toLowerCase());
    }
    
    public enum ServiceStatus {
        DRAFT,
        COMPILING,
        DEPLOYING,
        ACTIVE,
        INACTIVE,
        ERROR,
        ROLLBACK
    }
    
    // Business methods
    public String getJavaClassName() {
        return serviceName.substring(0, 1).toUpperCase() + serviceName.substring(1) + "Service";
    }
    
    public String getServiceName() {
        return serviceName;
    }
    
    public List<EntityDefinition> getEntities() {
        return entities;
    }
    
    public List<ApiEndpoint> getEndpoints() {
        return endpoints;
    }
    
    public String getDatabase() {
        return database;
    }
    
    public Integer getPort() {
        return port;
    }
}

/**
 * Embedded scaling configuration
 */
@Embeddable
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class ScalingConfiguration {
    
    private Boolean autoScalingEnabled;
    
    @Min(1)
    private Integer minReplicas;
    
    @Max(100)
    private Integer maxReplicas;
    
    @DecimalMin("0.1")
    @DecimalMax("100.0")
    private Double cpuThreshold;
    
    @DecimalMin("0.1")
    @DecimalMax("100.0")
    private Double memoryThreshold;
    
    public boolean isAutoScalingEnabled() {
        return Boolean.TRUE.equals(autoScalingEnabled);
    }
}

/**
 * Embedded deployment configuration
 */
@Embeddable
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class DeploymentConfiguration {
    
    @Enumerated(EnumType.STRING)
    private DeploymentStrategy strategy;
    
    @Min(1)
    private Integer replicas;
    
    @Enumerated(EnumType.STRING)
    private Environment environment;
    
    private String region;
    
    private String namespace;
    
    @ElementCollection
    @CollectionTable(name = "deployment_env_vars")
    private Map<String, String> environmentVariables;
    
    public enum DeploymentStrategy {
        ROLLING,
        BLUE_GREEN,
        CANARY
    }
    
    public enum Environment {
        DEV,
        STAGING,
        PROD
    }
}
