// Generated from com/universalbackend/compiler/dsl/BackendDSL.g4 by ANTLR 4.13.1
package com.universalbackend.compiler.dsl;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link BackendDSLParser}.
 */
public interface BackendDSLListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(BackendDSLParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(BackendDSLParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(BackendDSLParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(BackendDSLParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#serviceDefinition}.
	 * @param ctx the parse tree
	 */
	void enterServiceDefinition(BackendDSLParser.ServiceDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#serviceDefinition}.
	 * @param ctx the parse tree
	 */
	void exitServiceDefinition(BackendDSLParser.ServiceDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#serviceBody}.
	 * @param ctx the parse tree
	 */
	void enterServiceBody(BackendDSLParser.ServiceBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#serviceBody}.
	 * @param ctx the parse tree
	 */
	void exitServiceBody(BackendDSLParser.ServiceBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#scalingConfig}.
	 * @param ctx the parse tree
	 */
	void enterScalingConfig(BackendDSLParser.ScalingConfigContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#scalingConfig}.
	 * @param ctx the parse tree
	 */
	void exitScalingConfig(BackendDSLParser.ScalingConfigContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#entityDefinition}.
	 * @param ctx the parse tree
	 */
	void enterEntityDefinition(BackendDSLParser.EntityDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#entityDefinition}.
	 * @param ctx the parse tree
	 */
	void exitEntityDefinition(BackendDSLParser.EntityDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#field}.
	 * @param ctx the parse tree
	 */
	void enterField(BackendDSLParser.FieldContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#field}.
	 * @param ctx the parse tree
	 */
	void exitField(BackendDSLParser.FieldContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterDataType(BackendDSLParser.DataTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitDataType(BackendDSLParser.DataTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#validation}.
	 * @param ctx the parse tree
	 */
	void enterValidation(BackendDSLParser.ValidationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#validation}.
	 * @param ctx the parse tree
	 */
	void exitValidation(BackendDSLParser.ValidationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#apiDefinition}.
	 * @param ctx the parse tree
	 */
	void enterApiDefinition(BackendDSLParser.ApiDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#apiDefinition}.
	 * @param ctx the parse tree
	 */
	void exitApiDefinition(BackendDSLParser.ApiDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#endpoint}.
	 * @param ctx the parse tree
	 */
	void enterEndpoint(BackendDSLParser.EndpointContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#endpoint}.
	 * @param ctx the parse tree
	 */
	void exitEndpoint(BackendDSLParser.EndpointContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#httpMethod}.
	 * @param ctx the parse tree
	 */
	void enterHttpMethod(BackendDSLParser.HttpMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#httpMethod}.
	 * @param ctx the parse tree
	 */
	void exitHttpMethod(BackendDSLParser.HttpMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#authentication}.
	 * @param ctx the parse tree
	 */
	void enterAuthentication(BackendDSLParser.AuthenticationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#authentication}.
	 * @param ctx the parse tree
	 */
	void exitAuthentication(BackendDSLParser.AuthenticationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#rateLimit}.
	 * @param ctx the parse tree
	 */
	void enterRateLimit(BackendDSLParser.RateLimitContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#rateLimit}.
	 * @param ctx the parse tree
	 */
	void exitRateLimit(BackendDSLParser.RateLimitContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#deploymentDefinition}.
	 * @param ctx the parse tree
	 */
	void enterDeploymentDefinition(BackendDSLParser.DeploymentDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#deploymentDefinition}.
	 * @param ctx the parse tree
	 */
	void exitDeploymentDefinition(BackendDSLParser.DeploymentDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BackendDSLParser#deploymentOption}.
	 * @param ctx the parse tree
	 */
	void enterDeploymentOption(BackendDSLParser.DeploymentOptionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BackendDSLParser#deploymentOption}.
	 * @param ctx the parse tree
	 */
	void exitDeploymentOption(BackendDSLParser.DeploymentOptionContext ctx);
}