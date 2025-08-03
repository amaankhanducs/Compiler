package com.universalbackend.compiler.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import java.util.List;
import java.util.Map;

/**
 * API Endpoint Definition Model
 * 
 * Represents REST API endpoints defined in the DSL that will be converted
 * to Spring Boot controllers in the generated microservice.
 */
@Entity
@Table(name = "api_endpoints")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiEndpoint {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @NotBlank
    private String name;
    
    @NotBlank
    private String path;
    
    @Enumerated(EnumType.STRING)
    private HttpMethod method;
    
    private String handlerMethod;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_definition_id")
    private ServiceDefinition serviceDefinition;
    
    @Embedded
    private AuthenticationConfig authentication;
    
    @Embedded
    private RateLimitConfig rateLimit;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "apiEndpoint")
    private List<RequestParameter> requestParameters;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "apiEndpoint")
    private List<ResponseDefinition> responses;
    
    @ElementCollection
    @CollectionTable(name = "endpoint_headers")
    private Map<String, String> requiredHeaders;
    
    private String description;
    private Boolean deprecated;
    private String version;
    
    public enum HttpMethod {
        GET, POST, PUT, DELETE, PATCH, HEAD, OPTIONS
    }
    
    public String getControllerMethodName() {
        return handlerMethod != null ? handlerMethod : 
               method.name().toLowerCase() + name.substring(0, 1).toUpperCase() + name.substring(1);
    }
    
    public String getFullPath() {
        return path.startsWith("/") ? path : "/" + path;
    }
    
    // Additional accessor methods
    public HttpMethod getMethod() {
        return method;
    }
    
    public String getName() {
        return name;
    }
    
    public AuthenticationConfig getAuthentication() {
        return authentication;
    }
}

/**
 * Rate Limiting Configuration
 */
@Embeddable
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class RateLimitConfig {
    
    @Min(1)
    @Column(name = "rate_limit")
    private Integer limit;
    
    @Enumerated(EnumType.STRING)
    private TimeWindow timeWindow;
    
    @Column(name = "auth_key")
    private String key; // IP, User, API Key, etc.
    
    @Enumerated(EnumType.STRING)
    @Column(name = "rate_limit_type")
    private RateLimitType type;
    
    public enum TimeWindow {
        SECOND(1),
        MINUTE(60),
        HOUR(3600),
        DAY(86400);
        
        private final int seconds;
        
        TimeWindow(int seconds) {
            this.seconds = seconds;
        }
        
        public int getSeconds() {
            return seconds;
        }
    }
    
    public enum RateLimitType {
        FIXED_WINDOW,
        SLIDING_WINDOW,
        TOKEN_BUCKET,
        LEAKY_BUCKET
    }
    
    public boolean isEnabled() {
        return limit != null && limit > 0;
    }
}

/**
 * Request Parameter Definition
 */
@Entity
@Table(name = "request_parameters")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class RequestParameter {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @NotBlank
    private String name;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "parameter_type")
    private ParameterType type;
    
    @Enumerated(EnumType.STRING)
    private DataType dataType;
    
    private Boolean required;
    private String defaultValue;
    private String description;
    private String example;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "api_endpoint_id")
    private ApiEndpoint apiEndpoint;
    
    public enum ParameterType {
        PATH,
        QUERY,
        HEADER,
        BODY,
        FORM
    }
    
    public enum DataType {
        STRING,
        INTEGER,
        LONG,
        DOUBLE,
        BOOLEAN,
        DATE,
        DATETIME,
        ARRAY,
        OBJECT
    }
}

/**
 * Response Definition
 */
@Entity
@Table(name = "response_definitions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class ResponseDefinition {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    private Integer statusCode;
    private String description;
    private String mediaType;
    private String schema;
    private String example;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "api_endpoint_id")
    private ApiEndpoint apiEndpoint;
    
    @ElementCollection
    @CollectionTable(name = "response_headers")
    private Map<String, String> headers;
    
    public boolean isSuccessResponse() {
        return statusCode != null && statusCode >= 200 && statusCode < 300;
    }
    
    public boolean isErrorResponse() {
        return statusCode != null && statusCode >= 400;
    }
}
