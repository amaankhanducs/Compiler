// Generated from com/universalbackend/compiler/dsl/BackendDSL.g4 by ANTLR 4.13.1
package com.universalbackend.compiler.dsl;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link BackendDSLParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface BackendDSLVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(BackendDSLParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(BackendDSLParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#serviceDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceDefinition(BackendDSLParser.ServiceDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#serviceBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceBody(BackendDSLParser.ServiceBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#scalingConfig}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScalingConfig(BackendDSLParser.ScalingConfigContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#entityDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEntityDefinition(BackendDSLParser.EntityDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#field}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitField(BackendDSLParser.FieldContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDataType(BackendDSLParser.DataTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#validation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValidation(BackendDSLParser.ValidationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#apiDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitApiDefinition(BackendDSLParser.ApiDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#endpoint}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndpoint(BackendDSLParser.EndpointContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#httpMethod}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHttpMethod(BackendDSLParser.HttpMethodContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#authentication}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAuthentication(BackendDSLParser.AuthenticationContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#rateLimit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRateLimit(BackendDSLParser.RateLimitContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#deploymentDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeploymentDefinition(BackendDSLParser.DeploymentDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link BackendDSLParser#deploymentOption}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeploymentOption(BackendDSLParser.DeploymentOptionContext ctx);
}