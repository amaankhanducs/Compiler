package com.universalbackend.compiler.core.generator;

import com.squareup.javapoet.TypeSpec;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Generated Service Code Container
 * 
 * Holds all the generated TypeSpec objects that represent the complete
 * microservice code structure.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GeneratedServiceCode {
    
    private String serviceName;
    private String packageName;
    
    // Generated code components
    private List<TypeSpec> entities;
    private List<TypeSpec> repositories;
    private List<TypeSpec> services;
    private List<TypeSpec> controllers;
    private List<TypeSpec> configurations;
    private TypeSpec mainApplication;
    
    // Additional generated files
    private String pomXml;
    private String dockerfile;
    private String kubernetesManifest;
    private Map<String, String> configurationFiles;
    
    // Metadata
    private long generationTimestamp;
    private String generatedBy;
    private String version;
    
    public int getTotalGeneratedClasses() {
        return (entities != null ? entities.size() : 0) +
               (repositories != null ? repositories.size() : 0) +
               (services != null ? services.size() : 0) +
               (controllers != null ? controllers.size() : 0) +
               (configurations != null ? configurations.size() : 0) +
               (mainApplication != null ? 1 : 0);
    }
    
    public boolean hasEntities() {
        return entities != null && !entities.isEmpty();
    }
    
    public boolean hasControllers() {
        return controllers != null && !controllers.isEmpty();
    }
    
    public String getMainApplicationClassName() {
        return mainApplication != null ? mainApplication.name : null;
    }
    
    // Manual builder method as fallback for Lombok issues
    public static GeneratedServiceCodeBuilder builder() {
        return new GeneratedServiceCodeBuilder();
    }
    
    public static class GeneratedServiceCodeBuilder {
        private String serviceName;
        private String packageName;
        private List<TypeSpec> entities;
        private List<TypeSpec> repositories;
        private List<TypeSpec> services;
        private List<TypeSpec> controllers;
        private List<TypeSpec> configurations;
        private TypeSpec mainApplication;
        private String pomXml;
        private String dockerfile;
        private String kubernetesManifest;
        private Map<String, String> configurationFiles;
        private long generationTimestamp;
        private String generatedBy;
        private String version;
        
        public GeneratedServiceCodeBuilder serviceName(String serviceName) {
            this.serviceName = serviceName;
            return this;
        }
        
        public GeneratedServiceCodeBuilder packageName(String packageName) {
            this.packageName = packageName;
            return this;
        }
        
        public GeneratedServiceCodeBuilder entities(List<TypeSpec> entities) {
            this.entities = entities;
            return this;
        }
        
        public GeneratedServiceCodeBuilder repositories(List<TypeSpec> repositories) {
            this.repositories = repositories;
            return this;
        }
        
        public GeneratedServiceCodeBuilder services(List<TypeSpec> services) {
            this.services = services;
            return this;
        }
        
        public GeneratedServiceCodeBuilder controllers(List<TypeSpec> controllers) {
            this.controllers = controllers;
            return this;
        }
        
        public GeneratedServiceCodeBuilder configurations(List<TypeSpec> configurations) {
            this.configurations = configurations;
            return this;
        }
        
        public GeneratedServiceCodeBuilder mainApplication(TypeSpec mainApplication) {
            this.mainApplication = mainApplication;
            return this;
        }
        
        public GeneratedServiceCodeBuilder pomXml(String pomXml) {
            this.pomXml = pomXml;
            return this;
        }
        
        public GeneratedServiceCodeBuilder dockerfile(String dockerfile) {
            this.dockerfile = dockerfile;
            return this;
        }
        
        public GeneratedServiceCodeBuilder kubernetesManifest(String kubernetesManifest) {
            this.kubernetesManifest = kubernetesManifest;
            return this;
        }
        
        public GeneratedServiceCodeBuilder configurationFiles(Map<String, String> configurationFiles) {
            this.configurationFiles = configurationFiles;
            return this;
        }
        
        public GeneratedServiceCodeBuilder generationTimestamp(long generationTimestamp) {
            this.generationTimestamp = generationTimestamp;
            return this;
        }
        
        public GeneratedServiceCodeBuilder generatedBy(String generatedBy) {
            this.generatedBy = generatedBy;
            return this;
        }
        
        public GeneratedServiceCodeBuilder version(String version) {
            this.version = version;
            return this;
        }
        
        public GeneratedServiceCode build() {
            GeneratedServiceCode code = new GeneratedServiceCode();
            code.serviceName = this.serviceName;
            code.packageName = this.packageName;
            code.entities = this.entities;
            code.repositories = this.repositories;
            code.services = this.services;
            code.controllers = this.controllers;
            code.configurations = this.configurations;
            code.mainApplication = this.mainApplication;
            code.pomXml = this.pomXml;
            code.dockerfile = this.dockerfile;
            code.kubernetesManifest = this.kubernetesManifest;
            code.configurationFiles = this.configurationFiles;
            code.generationTimestamp = this.generationTimestamp;
            code.generatedBy = this.generatedBy;
            code.version = this.version;
            return code;
        }
    }
}
