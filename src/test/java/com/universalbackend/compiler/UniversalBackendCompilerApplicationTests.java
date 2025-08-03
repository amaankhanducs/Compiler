package com.universalbackend.compiler;

import com.universalbackend.compiler.core.orchestrator.UniversalBackendOrchestrator;
import com.universalbackend.compiler.core.parser.DSLParserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration Tests for Universal Backend Compiler
 * 
 * These tests demonstrate the complete functionality of the system
 */
@SpringBootTest
@ActiveProfiles("test")
class UniversalBackendCompilerApplicationTests {

    @Autowired
    private UniversalBackendOrchestrator orchestrator;
    
    @Autowired
    private DSLParserService dslParserService;

    @Test
    void contextLoads() {
        assertNotNull(orchestrator);
        assertNotNull(dslParserService);
    }

    @Test
    void testDSLValidation() {
        String validDSL = """
                service UserService {
                    port: 8081
                    database: "postgresql"
                    monitoring: true
                }
                
                entity User {
                    name: string required
                    email: email required unique
                    age: number min(18) max(120)
                }
                
                api UserAPI {
                    GET "/users" -> getUsers auth: jwt
                    POST "/users" -> createUser auth: jwt
                    GET "/users/{id}" -> getUser auth: jwt
                }
                
                deployment {
                    strategy: blue-green
                    replicas: 3
                    environment: prod
                }
                """;
        
        var validationResult = orchestrator.validateDSL(validDSL);
        assertTrue(validationResult.isValid(), "Valid DSL should pass validation");
    }

    @Test
    void testInvalidDSLValidation() {
        String invalidDSL = """
                service {
                    port: 999999
                }
                """;
        
        var validationResult = orchestrator.validateDSL(invalidDSL);
        assertFalse(validationResult.isValid(), "Invalid DSL should fail validation");
        assertNotNull(validationResult.getErrors());
        assertFalse(validationResult.getErrors().isEmpty());
    }

    @Test
    void testDSLParsing() {
        String dslCode = """
                service ProductService {
                    port: 8082
                    database: "h2"
                    monitoring: true
                }
                """;
        
        assertDoesNotThrow(() -> {
            var services = dslParserService.parseDSL(dslCode);
            assertFalse(services.isEmpty());
            assertEquals("ProductService", services.get(0).getServiceName());
            assertEquals(8082, services.get(0).getPort());
        });
    }
}
