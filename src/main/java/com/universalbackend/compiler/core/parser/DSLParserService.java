package com.universalbackend.compiler.core.parser;

import com.universalbackend.compiler.core.model.ServiceDefinition;
import com.universalbackend.compiler.dsl.BackendDSLLexer;
import com.universalbackend.compiler.dsl.BackendDSLParser;
import lombok.extern.slf4j.Slf4j;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * DSL Parser Service - The Heart of the Universal Backend Compiler
 * 
 * This service uses ANTLR to parse the custom DSL and convert it into
 * internal service definitions that can be used for code generation.
 * 
 * This is a CRITICAL component that demonstrates:
 * - Advanced parsing techniques
 * - Custom language design
 * - Abstract Syntax Tree processing
 * - Enterprise-level error handling
 */
@Service
@Slf4j
public class DSLParserService {

    /**
     * Parse DSL input and return structured service definitions
     * 
     * @param dslInput The DSL code as string
     * @return List of parsed service definitions
     * @throws DSLParsingException if parsing fails
     */
    public List<ServiceDefinition> parseDSL(String dslInput) throws DSLParsingException {
        log.info("🔍 Starting DSL parsing for input length: {}", dslInput.length());
        
        try {
            // Create lexer and parser
            CharStream input = CharStreams.fromString(dslInput);
            BackendDSLLexer lexer = new BackendDSLLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            BackendDSLParser parser = new BackendDSLParser(tokens);
            
            // Add error listener for detailed error reporting
            parser.removeErrorListeners();
            parser.addErrorListener(new DSLErrorListener());
            
            // Parse the input
            ParseTree tree = parser.program();
            
            // Convert parse tree to service definitions
            DSLVisitor visitor = new DSLVisitor();
            List<ServiceDefinition> services = visitor.visit(tree);
            
            log.info("✅ Successfully parsed {} service definitions", services.size());
            return services;
            
        } catch (Exception e) {
            log.error("❌ DSL parsing failed: {}", e.getMessage(), e);
            throw new DSLParsingException("Failed to parse DSL: " + e.getMessage(), e);
        }
    }
    
    /**
     * Validate DSL syntax without full parsing
     * 
     * @param dslInput The DSL code to validate
     * @return true if syntax is valid
     */
    public boolean validateDSL(String dslInput) {
        try {
            parseDSL(dslInput);
            return true;
        } catch (DSLParsingException e) {
            log.warn("DSL validation failed: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Get detailed syntax errors without throwing exceptions
     * 
     * @param dslInput The DSL code to check
     * @return List of syntax errors
     */
    public List<String> getSyntaxErrors(String dslInput) {
        List<String> errors = new ArrayList<>();
        
        try {
            CharStream input = CharStreams.fromString(dslInput);
            BackendDSLLexer lexer = new BackendDSLLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            BackendDSLParser parser = new BackendDSLParser(tokens);
            
            // Custom error listener to collect errors
            parser.removeErrorListeners();
            parser.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                      int line, int charPositionInLine, String msg,
                                      RecognitionException e) {
                    errors.add(String.format("Line %d:%d - %s", line, charPositionInLine, msg));
                }
            });
            
            parser.program();
            
        } catch (Exception e) {
            errors.add("Fatal parsing error: " + e.getMessage());
        }
        
        return errors;
    }
}

/**
 * Custom exception for DSL parsing errors
 */
class DSLParsingException extends Exception {
    public DSLParsingException(String message, Throwable cause) {
        super(message, cause);
    }
}

/**
 * Custom error listener for detailed error reporting
 */
class DSLErrorListener extends BaseErrorListener {
    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                          int line, int charPositionInLine, String msg,
                          RecognitionException e) {
        throw new RuntimeException(String.format("Syntax error at line %d:%d - %s", 
                                 line, charPositionInLine, msg));
    }
}
