package com.universalbackend.compiler.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.util.List;

/**
 * Authentication Configuration
 */
@Embeddable
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationConfig {
    
    @Enumerated(EnumType.STRING)
    private AuthType type;
    
    private String realm;
    private String issuer;
    private String audience;
    
    @ElementCollection
    @CollectionTable(name = "auth_scopes")
    private List<String> requiredScopes;
    
    @ElementCollection
    @CollectionTable(name = "auth_roles")
    private List<String> requiredRoles;
    
    public enum AuthType {
        NONE,
        BASIC,
        JWT,
        OAUTH2,
        API_KEY,
        CUSTOM
    }
    
    public boolean isSecured() {
        return type != null && !AuthType.NONE.equals(type);
    }
}
