package com.universalbackend.compiler.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * Entity Definition Model
 * 
 * Represents a data entity defined in the DSL that will be converted
 * to a JPA entity in the generated microservice.
 */
@Entity
@Table(name = "entity_definitions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EntityDefinition {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @NotBlank
    private String entityName;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_definition_id")
    private ServiceDefinition serviceDefinition;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "entityDefinition")
    private List<FieldDefinition> fields;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "entityDefinition")
    private List<RelationshipDefinition> relationships;
    
    private Boolean auditEnabled;
    private Boolean softDeleteEnabled;
    
    public String getJavaClassName() {
        return entityName.substring(0, 1).toUpperCase() + entityName.substring(1);
    }
    
    public String getTableName() {
        return entityName.toLowerCase() + "s";
    }
}
