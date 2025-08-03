package com.universalbackend.compiler.core.orchestrator;

import com.universalbackend.compiler.core.compilation.CompilationResult;
import com.universalbackend.compiler.core.compilation.DynamicCompilationService;
import com.universalbackend.compiler.core.deployment.DeploymentService;
import com.universalbackend.compiler.core.generator.CodeGenerationService;
import com.universalbackend.compiler.core.generator.GeneratedServiceCode;
import com.universalbackend.compiler.core.model.ServiceDefinition;
import com.universalbackend.compiler.core.model.EntityDefinition;
import com.universalbackend.compiler.core.model.ApiEndpoint;
import com.universalbackend.compiler.core.parser.DSLParserService;
import com.universalbackend.compiler.core.runtime.RuntimeManagerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

/**
 * Universal Backend Orchestrator Service
 * 
 * This is the MASTER SERVICE that orchestrates the entire Universal Backend Compiler workflow:
 * 
 * 1. DSL Parsing → Parse high-level business logic definitions
 * 2. Code Generation → Generate complete Spring Boot microservices
 * 3. Dynamic Compilation → Compile generated code in runtime
 * 4. Deployment → Deploy to containers/Kubernetes
 * 5. Runtime Management → Hot-swapping, scaling, monitoring
 * 
 * This demonstrates:
 * - Enterprise orchestration patterns
 * - Async processing with CompletableFuture
 * - Transaction management
 * - Error handling and rollback mechanisms
 * - Real-time system monitoring
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class UniversalBackendOrchestrator {
    
    private final DSLParserService dslParserService;
    private final CodeGenerationService codeGenerationService;
    private final DynamicCompilationService compilationService;
    private final DeploymentService deploymentService;
    private final RuntimeManagerService runtimeManagerService;
    
    /**
     * Complete end-to-end pipeline: DSL → Deployed Microservice
     * 
     * This is the CORE method that demonstrates the entire Universal Backend Compiler capability
     */
    @Transactional
    public CompletableFuture<DeploymentResult> compileAndDeployFromDSL(CompilationRequest request) {
        log.info("🚀 Starting Universal Backend Compilation Pipeline for: {}", request.getName());
        
        return CompletableFuture.supplyAsync(() -> {
            try {
                // Phase 1: Parse DSL
                log.info("📝 Phase 1: Parsing DSL...");
                List<ServiceDefinition> serviceDefinitions = dslParserService.parseDSL(request.getDslCode());
                
                if (serviceDefinitions.isEmpty()) {
                    return DeploymentResult.failure("No services defined in DSL");
                }
                
                ServiceDefinition primaryService = serviceDefinitions.get(0);
                primaryService.setCreatedBy(request.getCreatedBy());
                
                // Phase 2: Generate Code
                log.info("🏗️ Phase 2: Generating Spring Boot code...");
                GeneratedServiceCode generatedCode = codeGenerationService.generateMicroservice(primaryService);
                
                // Phase 3: Compile
                log.info("🔨 Phase 3: Dynamic compilation...");
                CompilationResult compilationResult = compilationService.compileService(generatedCode);
                
                if (!compilationResult.isSuccess()) {
                    return DeploymentResult.failure("Compilation failed: " + compilationResult.getMessage())
                            .withCompilationResult(compilationResult);
                }
                
                // Phase 4: Deploy
                log.info("🚢 Phase 4: Deploying to runtime...");
                DeploymentResult deploymentResult = deploymentService.deployService(
                        compilationResult, primaryService, request.getDeploymentConfig());
                
                if (deploymentResult.isSuccess()) {
                    // Phase 5: Register with Runtime Manager
                    log.info("⚙️ Phase 5: Registering with runtime manager...");
                    runtimeManagerService.registerService(deploymentResult.getServiceInstance());
                    
                    log.info("✅ Universal Backend Compilation Pipeline completed successfully!");
                    log.info("🌐 Service '{}' is now live at: {}", 
                            primaryService.getServiceName(), 
                            deploymentResult.getServiceUrl());
                }
                
                return deploymentResult.withCompilationResult(compilationResult);
                
            } catch (Exception e) {
                log.error("❌ Universal Backend Compilation Pipeline failed", e);
                return DeploymentResult.failure("Pipeline error: " + e.getMessage());
            }
        });
    }
    
    /**
     * Hot-swap service logic without downtime
     * 
     * This demonstrates zero-downtime deployment with A/B testing capabilities
     */
    public CompletableFuture<DeploymentResult> hotSwapService(String serviceId, String newDslCode) {
        log.info("🔥 Starting hot-swap for service: {}", serviceId);
        
        return CompletableFuture.supplyAsync(() -> {
            try {
                // Get current service instance
                ServiceInstance currentInstance = runtimeManagerService.getServiceInstance(serviceId);
                if (currentInstance == null) {
                    return DeploymentResult.failure("Service not found: " + serviceId);
                }
                
                // Parse new DSL
                List<ServiceDefinition> newServiceDefs = dslParserService.parseDSL(newDslCode);
                ServiceDefinition newServiceDef = newServiceDefs.get(0);
                
                // Generate and compile new version
                GeneratedServiceCode newCode = codeGenerationService.generateMicroservice(newServiceDef);
                CompilationResult newCompilation = compilationService.compileService(newCode);
                
                if (!newCompilation.isSuccess()) {
                    return DeploymentResult.failure("Hot-swap compilation failed")
                            .withCompilationResult(newCompilation);
                }
                
                // Deploy new version alongside current (Blue-Green deployment)
                DeploymentConfig hotSwapConfig = DeploymentConfig.builder()
                        .strategy(DeploymentConfig.Strategy.BLUE_GREEN)
                        .enableABTesting(true)
                        .trafficSplitPercentage(10) // Start with 10% traffic to new version
                        .build();
                
                DeploymentResult newDeployment = deploymentService.deployService(
                        newCompilation, newServiceDef, hotSwapConfig);
                
                if (newDeployment.isSuccess()) {
                    // Register new version and start traffic splitting
                    runtimeManagerService.startABTesting(currentInstance, newDeployment.getServiceInstance());
                    
                    log.info("🔄 Hot-swap initiated: {} -> {}", 
                            currentInstance.getVersion(), 
                            newDeployment.getServiceInstance().getVersion());
                }
                
                return newDeployment;
                
            } catch (Exception e) {
                log.error("❌ Hot-swap failed for service: {}", serviceId, e);
                return DeploymentResult.failure("Hot-swap error: " + e.getMessage());
            }
        });
    }
    
    /**
     * Rollback to previous version
     */
    public CompletableFuture<DeploymentResult> rollbackService(String serviceId, String targetVersion) {
        log.info("⏪ Rolling back service {} to version {}", serviceId, targetVersion);
        
        return CompletableFuture.supplyAsync(() -> {
            try {
                return runtimeManagerService.rollbackToVersion(serviceId, targetVersion);
            } catch (Exception e) {
                log.error("❌ Rollback failed for service: {}", serviceId, e);
                return DeploymentResult.failure("Rollback error: " + e.getMessage());
            }
        });
    }
    
    /**
     * Scale service based on load
     */
    public CompletableFuture<ScalingResult> autoScaleService(String serviceId, ScalingMetrics metrics) {
        log.info("📈 Auto-scaling service {} based on metrics", serviceId);
        
        return CompletableFuture.supplyAsync(() -> {
            try {
                return runtimeManagerService.autoScale(serviceId, metrics);
            } catch (Exception e) {
                log.error("❌ Auto-scaling failed for service: {}", serviceId, e);
                return ScalingResult.failure("Scaling error: " + e.getMessage());
            }
        });
    }
    
    /**
     * Get real-time service health and metrics
     */
    public ServiceHealthReport getServiceHealth(String serviceId) {
        return runtimeManagerService.getServiceHealth(serviceId);
    }
    
    /**
     * List all running services with their versions and status
     */
    public List<ServiceInstance> getAllRunningServices() {
        return runtimeManagerService.getAllRunningServices();
    }
    
    /**
     * Validate DSL without full compilation
     */
    public DSLValidationResult validateDSL(String dslCode) {
        try {
            List<String> errors = dslParserService.getSyntaxErrors(dslCode);
            
            if (errors.isEmpty()) {
                // Also validate business logic
                List<ServiceDefinition> services = dslParserService.parseDSL(dslCode);
                List<String> businessLogicErrors = validateBusinessLogic(services);
                
                if (businessLogicErrors.isEmpty()) {
                    return DSLValidationResult.valid("DSL is valid and ready for compilation");
                } else {
                    return DSLValidationResult.invalid("Business logic validation failed")
                            .withErrors(businessLogicErrors);
                }
            } else {
                return DSLValidationResult.invalid("Syntax errors found")
                        .withErrors(errors);
            }
            
        } catch (Exception e) {
            return DSLValidationResult.invalid("Validation error: " + e.getMessage());
        }
    }
    
    private List<String> validateBusinessLogic(List<ServiceDefinition> services) {
        List<String> errors = new ArrayList<>();
        
        for (ServiceDefinition service : services) {
            // Validate port ranges
            if (service.getPort() != null && (service.getPort() < 1000 || service.getPort() > 65535)) {
                errors.add("Invalid port range for service " + service.getServiceName());
            }
            
            // Validate entity relationships
            if (service.getEntities() != null) {
                for (EntityDefinition entity : service.getEntities()) {
                    if (entity.getFields() == null || entity.getFields().isEmpty()) {
                        errors.add("Entity " + entity.getEntityName() + " has no fields defined");
                    }
                }
            }
            
            // Validate API endpoints
            if (service.getEndpoints() != null) {
                for (ApiEndpoint endpoint : service.getEndpoints()) {
                    if (endpoint.getPath() == null || endpoint.getPath().trim().isEmpty()) {
                        errors.add("Endpoint " + endpoint.getName() + " has no path defined");
                    }
                }
            }
        }
        
        return errors;
    }
}
