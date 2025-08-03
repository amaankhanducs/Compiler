package com.universalbackend.compiler.core.parser;

import com.universalbackend.compiler.core.model.ServiceDefinition;
import com.universalbackend.compiler.dsl.BackendDSLBaseVisitor;
import com.universalbackend.compiler.dsl.BackendDSLParser;

import java.util.ArrayList;
import java.util.List;

/**
 * DSL Visitor for converting parse tree to service definitions
 * 
 * This class implements the Visitor pattern to traverse the ANTLR parse tree
 * and convert it into our internal service definition models.
 */
public class DSLVisitor extends BackendDSLBaseVisitor<List<ServiceDefinition>> {
    
    @Override
    public List<ServiceDefinition> visitProgram(BackendDSLParser.ProgramContext ctx) {
        List<ServiceDefinition> services = new ArrayList<>();
        
        for (BackendDSLParser.StatementContext statement : ctx.statement()) {
            if (statement.serviceDefinition() != null) {
                List<ServiceDefinition> parsedServices = visitServiceDefinition(statement.serviceDefinition());
                if (parsedServices != null && !parsedServices.isEmpty()) {
                    services.addAll(parsedServices);
                }
            }
        }
        
        return services;
    }
    
    @Override
    public List<ServiceDefinition> visitServiceDefinition(BackendDSLParser.ServiceDefinitionContext ctx) {
        ServiceDefinition.ServiceDefinitionBuilder builder = ServiceDefinition.builder();
        
        // Set service name
        if (ctx.serviceName != null) {
            builder.serviceName(ctx.serviceName.getText());
        }
        
        // Process service body
        for (BackendDSLParser.ServiceBodyContext body : ctx.serviceBody()) {
            if (body.port != null) {
                builder.port(Integer.parseInt(body.port.getText()));
            }
            if (body.database != null) {
                // Remove quotes from string
                String dbValue = body.database.getText();
                if (dbValue.startsWith("\"") && dbValue.endsWith("\"")) {
                    dbValue = dbValue.substring(1, dbValue.length() - 1);
                }
                builder.database(dbValue);
            }
            if (body.monitoring != null) {
                builder.monitoringEnabled(Boolean.parseBoolean(body.monitoring.getText()));
            }
        }
        
        builder.status(ServiceDefinition.ServiceStatus.DRAFT);
        
        ServiceDefinition service = builder.build();
        List<ServiceDefinition> result = new ArrayList<>();
        result.add(service);
        return result;
    }
}
