package com.universalbackend.compiler.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

/**
 * Security configuration for Universal Backend Compiler
 * 
 * This configuration:
 * - Disables CSRF for API endpoints to allow testing
 * - Enables basic authentication
 * - Allows access to Swagger UI and API documentation
 * - Secures all API endpoints with authentication
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF for API endpoints to allow testing
            .csrf(csrf -> csrf
                .ignoringRequestMatchers(
                    new AntPathRequestMatcher("/api/**"),
                    new AntPathRequestMatcher("/v3/api-docs/**"),
                    new AntPathRequestMatcher("/swagger-ui/**")
                )
            )
            
            // Configure authorization
            .authorizeHttpRequests(authz -> authz
                // Allow public access to health check and documentation
                .requestMatchers("/actuator/health").permitAll()
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").authenticated()
                
                // Secure all API endpoints
                .requestMatchers("/api/**").authenticated()
                
                // Allow everything else
                .anyRequest().authenticated()
            )
            
            // Enable HTTP Basic authentication
            .httpBasic(basic -> {})
            
            // Configure headers
            .headers(headers -> headers
                .frameOptions(frame -> frame.deny())
                .contentTypeOptions(cto -> {})
                .httpStrictTransportSecurity(hstsConfig -> hstsConfig
                    .maxAgeInSeconds(31536000)
                    .includeSubDomains(true)
                )
            );

        return http.build();
    }
}
