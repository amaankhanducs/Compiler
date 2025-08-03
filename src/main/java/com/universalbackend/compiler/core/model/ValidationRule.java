package com.universalbackend.compiler.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;

/**
 * Validation Rule Model
 */
@Entity
@Table(name = "validation_rules")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ValidationRule {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @Enumerated(EnumType.STRING)
    private ValidationType type;
    
    @Column(name = "validation_value")
    private String value;
    private String message;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "field_definition_id")
    private FieldDefinition fieldDefinition;
    
    public enum ValidationType {
        REQUIRED,
        MIN_LENGTH,
        MAX_LENGTH,
        MIN_VALUE,
        MAX_VALUE,
        PATTERN,
        EMAIL,
        URL,
        UNIQUE
    }
}
