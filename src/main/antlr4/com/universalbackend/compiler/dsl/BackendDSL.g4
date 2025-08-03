grammar BackendDSL;

// Entry point
program: statement* EOF;

// Main statements
statement: 
    serviceDefinition
    | entityDefinition
    | apiDefinition
    | deploymentDefinition
    ;

// Service Definition
serviceDefinition: 
    'service' serviceName=ID '{' 
        serviceBody* 
    '}';

serviceBody:
    'port:' port=NUMBER
    | 'database:' database=STRING
    | 'scaling:' scaling=scalingConfig
    | 'monitoring:' monitoring=BOOLEAN
    ;

scalingConfig:
    'auto' '{' 
        'min:' min=NUMBER 
        'max:' max=NUMBER 
        'cpu:' cpu=NUMBER '%'
    '}';

// Entity Definition
entityDefinition:
    'entity' entityName=ID '{' 
        field* 
    '}';

field:
    fieldName=ID ':' fieldType=dataType validation*;

dataType:
    'string' | 'number' | 'boolean' | 'date' | 'email' | 'url'
    | 'array<' dataType '>'
    | 'object<' ID '>';

validation:
    'required' | 'unique' | 'min(' NUMBER ')' | 'max(' NUMBER ')';

// API Definition
apiDefinition:
    'api' apiName=ID '{' 
        endpoint* 
    '}';

endpoint:
    method=httpMethod path=STRING '->' handler=ID authentication? rateLimit?;

httpMethod: 'GET' | 'POST' | 'PUT' | 'DELETE' | 'PATCH';

authentication: 'auth:' authType=('jwt' | 'oauth' | 'api-key');

rateLimit: 'limit:' limit=NUMBER '/' timeWindow=('second' | 'minute' | 'hour');

// Deployment Definition
deploymentDefinition:
    'deployment' '{' 
        deploymentOption* 
    '}';

deploymentOption:
    'strategy:' strategy=('blue-green' | 'rolling' | 'canary')
    | 'replicas:' replicas=NUMBER
    | 'environment:' env=('dev' | 'staging' | 'prod')
    | 'region:' region=STRING
    ;

// Lexer rules
ID: [a-zA-Z_][a-zA-Z0-9_]*;
NUMBER: [0-9]+('.'[0-9]+)?;
STRING: '"' (~["\r\n])* '"';
BOOLEAN: 'true' | 'false';

// Whitespace and comments
WS: [ \t\r\n]+ -> skip;
COMMENT: '//' ~[\r\n]* -> skip;
BLOCK_COMMENT: '/*' .*? '*/' -> skip;
