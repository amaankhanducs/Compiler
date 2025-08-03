package com.universalbackend.compiler.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * Field Definition Model
 */
@Entity
@Table(name = "field_definitions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FieldDefinition {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @NotBlank
    private String fieldName;
    
    @Enumerated(EnumType.STRING)
    private DataType dataType;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entity_definition_id")
    private EntityDefinition entityDefinition;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "fieldDefinition")
    private List<ValidationRule> validationRules;
    
    private Boolean required;
    @Column(name = "is_unique")
    private Boolean unique;
    private String defaultValue;
    private Integer maxLength;
    private Integer minLength;
    
    public enum DataType {
        STRING,
        NUMBER,
        INTEGER,
        DECIMAL,
        BOOLEAN,
        DATE,
        DATETIME,
        EMAIL,
        URL,
        ARRAY,
        OBJECT,
        JSON
    }
    
    public String getJavaType() {
        return switch (dataType) {
            case STRING, EMAIL, URL -> "String";
            case NUMBER, DECIMAL -> "BigDecimal";
            case INTEGER -> "Integer";
            case BOOLEAN -> "Boolean";
            case DATE -> "LocalDate";
            case DATETIME -> "LocalDateTime";
            case ARRAY -> "List<String>";
            case OBJECT, JSON -> "Object";
        };
    }
}
