package com.universalbackend.compiler.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;

/**
 * Relationship Definition Model
 */
@Entity
@Table(name = "relationship_definitions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RelationshipDefinition {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @Enumerated(EnumType.STRING)
    private RelationshipType type;
    
    private String targetEntity;
    private String mappedBy;
    private String joinColumn;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entity_definition_id")
    private EntityDefinition entityDefinition;
    
    public enum RelationshipType {
        ONE_TO_ONE,
        ONE_TO_MANY,
        MANY_TO_ONE,
        MANY_TO_MANY
    }
}
