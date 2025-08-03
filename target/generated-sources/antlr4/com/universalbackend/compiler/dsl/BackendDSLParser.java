// Generated from com/universalbackend/compiler/dsl/BackendDSL.g4 by ANTLR 4.13.1
package com.universalbackend.compiler.dsl;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class BackendDSLParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, T__32=33, T__33=34, T__34=35, T__35=36, T__36=37, T__37=38, 
		T__38=39, T__39=40, T__40=41, T__41=42, T__42=43, T__43=44, T__44=45, 
		T__45=46, T__46=47, T__47=48, T__48=49, T__49=50, T__50=51, T__51=52, 
		T__52=53, T__53=54, T__54=55, ID=56, NUMBER=57, STRING=58, BOOLEAN=59, 
		WS=60, COMMENT=61, BLOCK_COMMENT=62;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_serviceDefinition = 2, RULE_serviceBody = 3, 
		RULE_scalingConfig = 4, RULE_entityDefinition = 5, RULE_field = 6, RULE_dataType = 7, 
		RULE_validation = 8, RULE_apiDefinition = 9, RULE_endpoint = 10, RULE_httpMethod = 11, 
		RULE_authentication = 12, RULE_rateLimit = 13, RULE_deploymentDefinition = 14, 
		RULE_deploymentOption = 15;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "serviceDefinition", "serviceBody", "scalingConfig", 
			"entityDefinition", "field", "dataType", "validation", "apiDefinition", 
			"endpoint", "httpMethod", "authentication", "rateLimit", "deploymentDefinition", 
			"deploymentOption"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'service'", "'{'", "'}'", "'port:'", "'database:'", "'scaling:'", 
			"'monitoring:'", "'auto'", "'min:'", "'max:'", "'cpu:'", "'%'", "'entity'", 
			"':'", "'string'", "'number'", "'boolean'", "'date'", "'email'", "'url'", 
			"'array<'", "'>'", "'object<'", "'required'", "'unique'", "'min('", "')'", 
			"'max('", "'api'", "'->'", "'GET'", "'POST'", "'PUT'", "'DELETE'", "'PATCH'", 
			"'auth:'", "'jwt'", "'oauth'", "'api-key'", "'limit:'", "'/'", "'second'", 
			"'minute'", "'hour'", "'deployment'", "'strategy:'", "'blue-green'", 
			"'rolling'", "'canary'", "'replicas:'", "'environment:'", "'dev'", "'staging'", 
			"'prod'", "'region:'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, "ID", "NUMBER", "STRING", 
			"BOOLEAN", "WS", "COMMENT", "BLOCK_COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "BackendDSL.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public BackendDSLParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(BackendDSLParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(35);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 35184908967938L) != 0)) {
				{
				{
				setState(32);
				statement();
				}
				}
				setState(37);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(38);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public ServiceDefinitionContext serviceDefinition() {
			return getRuleContext(ServiceDefinitionContext.class,0);
		}
		public EntityDefinitionContext entityDefinition() {
			return getRuleContext(EntityDefinitionContext.class,0);
		}
		public ApiDefinitionContext apiDefinition() {
			return getRuleContext(ApiDefinitionContext.class,0);
		}
		public DeploymentDefinitionContext deploymentDefinition() {
			return getRuleContext(DeploymentDefinitionContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(44);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__0:
				enterOuterAlt(_localctx, 1);
				{
				setState(40);
				serviceDefinition();
				}
				break;
			case T__12:
				enterOuterAlt(_localctx, 2);
				{
				setState(41);
				entityDefinition();
				}
				break;
			case T__28:
				enterOuterAlt(_localctx, 3);
				{
				setState(42);
				apiDefinition();
				}
				break;
			case T__44:
				enterOuterAlt(_localctx, 4);
				{
				setState(43);
				deploymentDefinition();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServiceDefinitionContext extends ParserRuleContext {
		public Token serviceName;
		public TerminalNode ID() { return getToken(BackendDSLParser.ID, 0); }
		public List<ServiceBodyContext> serviceBody() {
			return getRuleContexts(ServiceBodyContext.class);
		}
		public ServiceBodyContext serviceBody(int i) {
			return getRuleContext(ServiceBodyContext.class,i);
		}
		public ServiceDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_serviceDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterServiceDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitServiceDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitServiceDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServiceDefinitionContext serviceDefinition() throws RecognitionException {
		ServiceDefinitionContext _localctx = new ServiceDefinitionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_serviceDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(46);
			match(T__0);
			setState(47);
			((ServiceDefinitionContext)_localctx).serviceName = match(ID);
			setState(48);
			match(T__1);
			setState(52);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 240L) != 0)) {
				{
				{
				setState(49);
				serviceBody();
				}
				}
				setState(54);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(55);
			match(T__2);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServiceBodyContext extends ParserRuleContext {
		public Token port;
		public Token database;
		public ScalingConfigContext scaling;
		public Token monitoring;
		public TerminalNode NUMBER() { return getToken(BackendDSLParser.NUMBER, 0); }
		public TerminalNode STRING() { return getToken(BackendDSLParser.STRING, 0); }
		public ScalingConfigContext scalingConfig() {
			return getRuleContext(ScalingConfigContext.class,0);
		}
		public TerminalNode BOOLEAN() { return getToken(BackendDSLParser.BOOLEAN, 0); }
		public ServiceBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_serviceBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterServiceBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitServiceBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitServiceBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServiceBodyContext serviceBody() throws RecognitionException {
		ServiceBodyContext _localctx = new ServiceBodyContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_serviceBody);
		try {
			setState(65);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__3:
				enterOuterAlt(_localctx, 1);
				{
				setState(57);
				match(T__3);
				setState(58);
				((ServiceBodyContext)_localctx).port = match(NUMBER);
				}
				break;
			case T__4:
				enterOuterAlt(_localctx, 2);
				{
				setState(59);
				match(T__4);
				setState(60);
				((ServiceBodyContext)_localctx).database = match(STRING);
				}
				break;
			case T__5:
				enterOuterAlt(_localctx, 3);
				{
				setState(61);
				match(T__5);
				setState(62);
				((ServiceBodyContext)_localctx).scaling = scalingConfig();
				}
				break;
			case T__6:
				enterOuterAlt(_localctx, 4);
				{
				setState(63);
				match(T__6);
				setState(64);
				((ServiceBodyContext)_localctx).monitoring = match(BOOLEAN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ScalingConfigContext extends ParserRuleContext {
		public Token min;
		public Token max;
		public Token cpu;
		public List<TerminalNode> NUMBER() { return getTokens(BackendDSLParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(BackendDSLParser.NUMBER, i);
		}
		public ScalingConfigContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_scalingConfig; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterScalingConfig(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitScalingConfig(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitScalingConfig(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ScalingConfigContext scalingConfig() throws RecognitionException {
		ScalingConfigContext _localctx = new ScalingConfigContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_scalingConfig);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			match(T__7);
			setState(68);
			match(T__1);
			setState(69);
			match(T__8);
			setState(70);
			((ScalingConfigContext)_localctx).min = match(NUMBER);
			setState(71);
			match(T__9);
			setState(72);
			((ScalingConfigContext)_localctx).max = match(NUMBER);
			setState(73);
			match(T__10);
			setState(74);
			((ScalingConfigContext)_localctx).cpu = match(NUMBER);
			setState(75);
			match(T__11);
			setState(76);
			match(T__2);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EntityDefinitionContext extends ParserRuleContext {
		public Token entityName;
		public TerminalNode ID() { return getToken(BackendDSLParser.ID, 0); }
		public List<FieldContext> field() {
			return getRuleContexts(FieldContext.class);
		}
		public FieldContext field(int i) {
			return getRuleContext(FieldContext.class,i);
		}
		public EntityDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_entityDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterEntityDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitEntityDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitEntityDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EntityDefinitionContext entityDefinition() throws RecognitionException {
		EntityDefinitionContext _localctx = new EntityDefinitionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_entityDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(T__12);
			setState(79);
			((EntityDefinitionContext)_localctx).entityName = match(ID);
			setState(80);
			match(T__1);
			setState(84);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ID) {
				{
				{
				setState(81);
				field();
				}
				}
				setState(86);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(87);
			match(T__2);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FieldContext extends ParserRuleContext {
		public Token fieldName;
		public DataTypeContext fieldType;
		public TerminalNode ID() { return getToken(BackendDSLParser.ID, 0); }
		public DataTypeContext dataType() {
			return getRuleContext(DataTypeContext.class,0);
		}
		public List<ValidationContext> validation() {
			return getRuleContexts(ValidationContext.class);
		}
		public ValidationContext validation(int i) {
			return getRuleContext(ValidationContext.class,i);
		}
		public FieldContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_field; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitField(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldContext field() throws RecognitionException {
		FieldContext _localctx = new FieldContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_field);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(89);
			((FieldContext)_localctx).fieldName = match(ID);
			setState(90);
			match(T__13);
			setState(91);
			((FieldContext)_localctx).fieldType = dataType();
			setState(95);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 385875968L) != 0)) {
				{
				{
				setState(92);
				validation();
				}
				}
				setState(97);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DataTypeContext extends ParserRuleContext {
		public DataTypeContext dataType() {
			return getRuleContext(DataTypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(BackendDSLParser.ID, 0); }
		public DataTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dataType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterDataType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitDataType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitDataType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DataTypeContext dataType() throws RecognitionException {
		DataTypeContext _localctx = new DataTypeContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_dataType);
		try {
			setState(111);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__14:
				enterOuterAlt(_localctx, 1);
				{
				setState(98);
				match(T__14);
				}
				break;
			case T__15:
				enterOuterAlt(_localctx, 2);
				{
				setState(99);
				match(T__15);
				}
				break;
			case T__16:
				enterOuterAlt(_localctx, 3);
				{
				setState(100);
				match(T__16);
				}
				break;
			case T__17:
				enterOuterAlt(_localctx, 4);
				{
				setState(101);
				match(T__17);
				}
				break;
			case T__18:
				enterOuterAlt(_localctx, 5);
				{
				setState(102);
				match(T__18);
				}
				break;
			case T__19:
				enterOuterAlt(_localctx, 6);
				{
				setState(103);
				match(T__19);
				}
				break;
			case T__20:
				enterOuterAlt(_localctx, 7);
				{
				setState(104);
				match(T__20);
				setState(105);
				dataType();
				setState(106);
				match(T__21);
				}
				break;
			case T__22:
				enterOuterAlt(_localctx, 8);
				{
				setState(108);
				match(T__22);
				setState(109);
				match(ID);
				setState(110);
				match(T__21);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValidationContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(BackendDSLParser.NUMBER, 0); }
		public ValidationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_validation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterValidation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitValidation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitValidation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValidationContext validation() throws RecognitionException {
		ValidationContext _localctx = new ValidationContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_validation);
		try {
			setState(121);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__23:
				enterOuterAlt(_localctx, 1);
				{
				setState(113);
				match(T__23);
				}
				break;
			case T__24:
				enterOuterAlt(_localctx, 2);
				{
				setState(114);
				match(T__24);
				}
				break;
			case T__25:
				enterOuterAlt(_localctx, 3);
				{
				setState(115);
				match(T__25);
				setState(116);
				match(NUMBER);
				setState(117);
				match(T__26);
				}
				break;
			case T__27:
				enterOuterAlt(_localctx, 4);
				{
				setState(118);
				match(T__27);
				setState(119);
				match(NUMBER);
				setState(120);
				match(T__26);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ApiDefinitionContext extends ParserRuleContext {
		public Token apiName;
		public TerminalNode ID() { return getToken(BackendDSLParser.ID, 0); }
		public List<EndpointContext> endpoint() {
			return getRuleContexts(EndpointContext.class);
		}
		public EndpointContext endpoint(int i) {
			return getRuleContext(EndpointContext.class,i);
		}
		public ApiDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_apiDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterApiDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitApiDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitApiDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ApiDefinitionContext apiDefinition() throws RecognitionException {
		ApiDefinitionContext _localctx = new ApiDefinitionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_apiDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(123);
			match(T__28);
			setState(124);
			((ApiDefinitionContext)_localctx).apiName = match(ID);
			setState(125);
			match(T__1);
			setState(129);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 66571993088L) != 0)) {
				{
				{
				setState(126);
				endpoint();
				}
				}
				setState(131);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(132);
			match(T__2);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EndpointContext extends ParserRuleContext {
		public HttpMethodContext method;
		public Token path;
		public Token handler;
		public HttpMethodContext httpMethod() {
			return getRuleContext(HttpMethodContext.class,0);
		}
		public TerminalNode STRING() { return getToken(BackendDSLParser.STRING, 0); }
		public TerminalNode ID() { return getToken(BackendDSLParser.ID, 0); }
		public AuthenticationContext authentication() {
			return getRuleContext(AuthenticationContext.class,0);
		}
		public RateLimitContext rateLimit() {
			return getRuleContext(RateLimitContext.class,0);
		}
		public EndpointContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endpoint; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterEndpoint(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitEndpoint(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitEndpoint(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndpointContext endpoint() throws RecognitionException {
		EndpointContext _localctx = new EndpointContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_endpoint);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			((EndpointContext)_localctx).method = httpMethod();
			setState(135);
			((EndpointContext)_localctx).path = match(STRING);
			setState(136);
			match(T__29);
			setState(137);
			((EndpointContext)_localctx).handler = match(ID);
			setState(139);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__35) {
				{
				setState(138);
				authentication();
				}
			}

			setState(142);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__39) {
				{
				setState(141);
				rateLimit();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HttpMethodContext extends ParserRuleContext {
		public HttpMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_httpMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterHttpMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitHttpMethod(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitHttpMethod(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HttpMethodContext httpMethod() throws RecognitionException {
		HttpMethodContext _localctx = new HttpMethodContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_httpMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 66571993088L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AuthenticationContext extends ParserRuleContext {
		public Token authType;
		public AuthenticationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_authentication; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterAuthentication(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitAuthentication(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitAuthentication(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AuthenticationContext authentication() throws RecognitionException {
		AuthenticationContext _localctx = new AuthenticationContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_authentication);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146);
			match(T__35);
			setState(147);
			((AuthenticationContext)_localctx).authType = _input.LT(1);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 962072674304L) != 0)) ) {
				((AuthenticationContext)_localctx).authType = (Token)_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RateLimitContext extends ParserRuleContext {
		public Token limit;
		public Token timeWindow;
		public TerminalNode NUMBER() { return getToken(BackendDSLParser.NUMBER, 0); }
		public RateLimitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rateLimit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterRateLimit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitRateLimit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitRateLimit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RateLimitContext rateLimit() throws RecognitionException {
		RateLimitContext _localctx = new RateLimitContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_rateLimit);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(149);
			match(T__39);
			setState(150);
			((RateLimitContext)_localctx).limit = match(NUMBER);
			setState(151);
			match(T__40);
			setState(152);
			((RateLimitContext)_localctx).timeWindow = _input.LT(1);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 30786325577728L) != 0)) ) {
				((RateLimitContext)_localctx).timeWindow = (Token)_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeploymentDefinitionContext extends ParserRuleContext {
		public List<DeploymentOptionContext> deploymentOption() {
			return getRuleContexts(DeploymentOptionContext.class);
		}
		public DeploymentOptionContext deploymentOption(int i) {
			return getRuleContext(DeploymentOptionContext.class,i);
		}
		public DeploymentDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_deploymentDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterDeploymentDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitDeploymentDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitDeploymentDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeploymentDefinitionContext deploymentDefinition() throws RecognitionException {
		DeploymentDefinitionContext _localctx = new DeploymentDefinitionContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_deploymentDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(154);
			match(T__44);
			setState(155);
			match(T__1);
			setState(159);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 39476865483669504L) != 0)) {
				{
				{
				setState(156);
				deploymentOption();
				}
				}
				setState(161);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(162);
			match(T__2);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeploymentOptionContext extends ParserRuleContext {
		public Token strategy;
		public Token replicas;
		public Token env;
		public Token region;
		public TerminalNode NUMBER() { return getToken(BackendDSLParser.NUMBER, 0); }
		public TerminalNode STRING() { return getToken(BackendDSLParser.STRING, 0); }
		public DeploymentOptionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_deploymentOption; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).enterDeploymentOption(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BackendDSLListener ) ((BackendDSLListener)listener).exitDeploymentOption(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof BackendDSLVisitor ) return ((BackendDSLVisitor<? extends T>)visitor).visitDeploymentOption(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeploymentOptionContext deploymentOption() throws RecognitionException {
		DeploymentOptionContext _localctx = new DeploymentOptionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_deploymentOption);
		int _la;
		try {
			setState(172);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__45:
				enterOuterAlt(_localctx, 1);
				{
				setState(164);
				match(T__45);
				setState(165);
				((DeploymentOptionContext)_localctx).strategy = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 985162418487296L) != 0)) ) {
					((DeploymentOptionContext)_localctx).strategy = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case T__49:
				enterOuterAlt(_localctx, 2);
				{
				setState(166);
				match(T__49);
				setState(167);
				((DeploymentOptionContext)_localctx).replicas = match(NUMBER);
				}
				break;
			case T__50:
				enterOuterAlt(_localctx, 3);
				{
				setState(168);
				match(T__50);
				setState(169);
				((DeploymentOptionContext)_localctx).env = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 31525197391593472L) != 0)) ) {
					((DeploymentOptionContext)_localctx).env = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case T__54:
				enterOuterAlt(_localctx, 4);
				{
				setState(170);
				match(T__54);
				setState(171);
				((DeploymentOptionContext)_localctx).region = match(STRING);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001>\u00af\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0001\u0000\u0005\u0000\"\b\u0000\n\u0000\f\u0000%\t\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001"+
		"-\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002"+
		"3\b\u0002\n\u0002\f\u00026\t\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0003\u0003B\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0005\u0005S\b\u0005\n\u0005\f\u0005V\t\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006^\b\u0006"+
		"\n\u0006\f\u0006a\t\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007p\b\u0007\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\bz\b\b\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0005\t\u0080\b\t\n\t\f\t\u0083\t\t\u0001\t"+
		"\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u008c\b\n\u0001"+
		"\n\u0003\n\u008f\b\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0005\u000e\u009e\b\u000e\n\u000e\f\u000e\u00a1\t\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u00ad\b\u000f\u0001\u000f\u0000"+
		"\u0000\u0010\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0018\u001a\u001c\u001e\u0000\u0005\u0001\u0000\u001f#\u0001\u0000%\'"+
		"\u0001\u0000*,\u0001\u0000/1\u0001\u000046\u00b9\u0000#\u0001\u0000\u0000"+
		"\u0000\u0002,\u0001\u0000\u0000\u0000\u0004.\u0001\u0000\u0000\u0000\u0006"+
		"A\u0001\u0000\u0000\u0000\bC\u0001\u0000\u0000\u0000\nN\u0001\u0000\u0000"+
		"\u0000\fY\u0001\u0000\u0000\u0000\u000eo\u0001\u0000\u0000\u0000\u0010"+
		"y\u0001\u0000\u0000\u0000\u0012{\u0001\u0000\u0000\u0000\u0014\u0086\u0001"+
		"\u0000\u0000\u0000\u0016\u0090\u0001\u0000\u0000\u0000\u0018\u0092\u0001"+
		"\u0000\u0000\u0000\u001a\u0095\u0001\u0000\u0000\u0000\u001c\u009a\u0001"+
		"\u0000\u0000\u0000\u001e\u00ac\u0001\u0000\u0000\u0000 \"\u0003\u0002"+
		"\u0001\u0000! \u0001\u0000\u0000\u0000\"%\u0001\u0000\u0000\u0000#!\u0001"+
		"\u0000\u0000\u0000#$\u0001\u0000\u0000\u0000$&\u0001\u0000\u0000\u0000"+
		"%#\u0001\u0000\u0000\u0000&\'\u0005\u0000\u0000\u0001\'\u0001\u0001\u0000"+
		"\u0000\u0000(-\u0003\u0004\u0002\u0000)-\u0003\n\u0005\u0000*-\u0003\u0012"+
		"\t\u0000+-\u0003\u001c\u000e\u0000,(\u0001\u0000\u0000\u0000,)\u0001\u0000"+
		"\u0000\u0000,*\u0001\u0000\u0000\u0000,+\u0001\u0000\u0000\u0000-\u0003"+
		"\u0001\u0000\u0000\u0000./\u0005\u0001\u0000\u0000/0\u00058\u0000\u0000"+
		"04\u0005\u0002\u0000\u000013\u0003\u0006\u0003\u000021\u0001\u0000\u0000"+
		"\u000036\u0001\u0000\u0000\u000042\u0001\u0000\u0000\u000045\u0001\u0000"+
		"\u0000\u000057\u0001\u0000\u0000\u000064\u0001\u0000\u0000\u000078\u0005"+
		"\u0003\u0000\u00008\u0005\u0001\u0000\u0000\u00009:\u0005\u0004\u0000"+
		"\u0000:B\u00059\u0000\u0000;<\u0005\u0005\u0000\u0000<B\u0005:\u0000\u0000"+
		"=>\u0005\u0006\u0000\u0000>B\u0003\b\u0004\u0000?@\u0005\u0007\u0000\u0000"+
		"@B\u0005;\u0000\u0000A9\u0001\u0000\u0000\u0000A;\u0001\u0000\u0000\u0000"+
		"A=\u0001\u0000\u0000\u0000A?\u0001\u0000\u0000\u0000B\u0007\u0001\u0000"+
		"\u0000\u0000CD\u0005\b\u0000\u0000DE\u0005\u0002\u0000\u0000EF\u0005\t"+
		"\u0000\u0000FG\u00059\u0000\u0000GH\u0005\n\u0000\u0000HI\u00059\u0000"+
		"\u0000IJ\u0005\u000b\u0000\u0000JK\u00059\u0000\u0000KL\u0005\f\u0000"+
		"\u0000LM\u0005\u0003\u0000\u0000M\t\u0001\u0000\u0000\u0000NO\u0005\r"+
		"\u0000\u0000OP\u00058\u0000\u0000PT\u0005\u0002\u0000\u0000QS\u0003\f"+
		"\u0006\u0000RQ\u0001\u0000\u0000\u0000SV\u0001\u0000\u0000\u0000TR\u0001"+
		"\u0000\u0000\u0000TU\u0001\u0000\u0000\u0000UW\u0001\u0000\u0000\u0000"+
		"VT\u0001\u0000\u0000\u0000WX\u0005\u0003\u0000\u0000X\u000b\u0001\u0000"+
		"\u0000\u0000YZ\u00058\u0000\u0000Z[\u0005\u000e\u0000\u0000[_\u0003\u000e"+
		"\u0007\u0000\\^\u0003\u0010\b\u0000]\\\u0001\u0000\u0000\u0000^a\u0001"+
		"\u0000\u0000\u0000_]\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000"+
		"`\r\u0001\u0000\u0000\u0000a_\u0001\u0000\u0000\u0000bp\u0005\u000f\u0000"+
		"\u0000cp\u0005\u0010\u0000\u0000dp\u0005\u0011\u0000\u0000ep\u0005\u0012"+
		"\u0000\u0000fp\u0005\u0013\u0000\u0000gp\u0005\u0014\u0000\u0000hi\u0005"+
		"\u0015\u0000\u0000ij\u0003\u000e\u0007\u0000jk\u0005\u0016\u0000\u0000"+
		"kp\u0001\u0000\u0000\u0000lm\u0005\u0017\u0000\u0000mn\u00058\u0000\u0000"+
		"np\u0005\u0016\u0000\u0000ob\u0001\u0000\u0000\u0000oc\u0001\u0000\u0000"+
		"\u0000od\u0001\u0000\u0000\u0000oe\u0001\u0000\u0000\u0000of\u0001\u0000"+
		"\u0000\u0000og\u0001\u0000\u0000\u0000oh\u0001\u0000\u0000\u0000ol\u0001"+
		"\u0000\u0000\u0000p\u000f\u0001\u0000\u0000\u0000qz\u0005\u0018\u0000"+
		"\u0000rz\u0005\u0019\u0000\u0000st\u0005\u001a\u0000\u0000tu\u00059\u0000"+
		"\u0000uz\u0005\u001b\u0000\u0000vw\u0005\u001c\u0000\u0000wx\u00059\u0000"+
		"\u0000xz\u0005\u001b\u0000\u0000yq\u0001\u0000\u0000\u0000yr\u0001\u0000"+
		"\u0000\u0000ys\u0001\u0000\u0000\u0000yv\u0001\u0000\u0000\u0000z\u0011"+
		"\u0001\u0000\u0000\u0000{|\u0005\u001d\u0000\u0000|}\u00058\u0000\u0000"+
		"}\u0081\u0005\u0002\u0000\u0000~\u0080\u0003\u0014\n\u0000\u007f~\u0001"+
		"\u0000\u0000\u0000\u0080\u0083\u0001\u0000\u0000\u0000\u0081\u007f\u0001"+
		"\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000\u0082\u0084\u0001"+
		"\u0000\u0000\u0000\u0083\u0081\u0001\u0000\u0000\u0000\u0084\u0085\u0005"+
		"\u0003\u0000\u0000\u0085\u0013\u0001\u0000\u0000\u0000\u0086\u0087\u0003"+
		"\u0016\u000b\u0000\u0087\u0088\u0005:\u0000\u0000\u0088\u0089\u0005\u001e"+
		"\u0000\u0000\u0089\u008b\u00058\u0000\u0000\u008a\u008c\u0003\u0018\f"+
		"\u0000\u008b\u008a\u0001\u0000\u0000\u0000\u008b\u008c\u0001\u0000\u0000"+
		"\u0000\u008c\u008e\u0001\u0000\u0000\u0000\u008d\u008f\u0003\u001a\r\u0000"+
		"\u008e\u008d\u0001\u0000\u0000\u0000\u008e\u008f\u0001\u0000\u0000\u0000"+
		"\u008f\u0015\u0001\u0000\u0000\u0000\u0090\u0091\u0007\u0000\u0000\u0000"+
		"\u0091\u0017\u0001\u0000\u0000\u0000\u0092\u0093\u0005$\u0000\u0000\u0093"+
		"\u0094\u0007\u0001\u0000\u0000\u0094\u0019\u0001\u0000\u0000\u0000\u0095"+
		"\u0096\u0005(\u0000\u0000\u0096\u0097\u00059\u0000\u0000\u0097\u0098\u0005"+
		")\u0000\u0000\u0098\u0099\u0007\u0002\u0000\u0000\u0099\u001b\u0001\u0000"+
		"\u0000\u0000\u009a\u009b\u0005-\u0000\u0000\u009b\u009f\u0005\u0002\u0000"+
		"\u0000\u009c\u009e\u0003\u001e\u000f\u0000\u009d\u009c\u0001\u0000\u0000"+
		"\u0000\u009e\u00a1\u0001\u0000\u0000\u0000\u009f\u009d\u0001\u0000\u0000"+
		"\u0000\u009f\u00a0\u0001\u0000\u0000\u0000\u00a0\u00a2\u0001\u0000\u0000"+
		"\u0000\u00a1\u009f\u0001\u0000\u0000\u0000\u00a2\u00a3\u0005\u0003\u0000"+
		"\u0000\u00a3\u001d\u0001\u0000\u0000\u0000\u00a4\u00a5\u0005.\u0000\u0000"+
		"\u00a5\u00ad\u0007\u0003\u0000\u0000\u00a6\u00a7\u00052\u0000\u0000\u00a7"+
		"\u00ad\u00059\u0000\u0000\u00a8\u00a9\u00053\u0000\u0000\u00a9\u00ad\u0007"+
		"\u0004\u0000\u0000\u00aa\u00ab\u00057\u0000\u0000\u00ab\u00ad\u0005:\u0000"+
		"\u0000\u00ac\u00a4\u0001\u0000\u0000\u0000\u00ac\u00a6\u0001\u0000\u0000"+
		"\u0000\u00ac\u00a8\u0001\u0000\u0000\u0000\u00ac\u00aa\u0001\u0000\u0000"+
		"\u0000\u00ad\u001f\u0001\u0000\u0000\u0000\r#,4AT_oy\u0081\u008b\u008e"+
		"\u009f\u00ac";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}