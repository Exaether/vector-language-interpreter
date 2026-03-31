grammar ArrayOperations;
/** Simple grammar on vector operations */
/* GRAMMAR RULES, annotated; lowercase letters */
program : (instruction)+ EOF;

instruction : simpleop #simpleopinstruction
    | complexop #complexopinstruction
    | vardecl #vardeclinstruction
    | affectation #affectationinstruction
    | varout #varoutinstruction
    ;
simpleop : SUM operand ';' #sum
    | PROD operand ';' #prod
    | MAX operand ';' #max
    | MIN operand ';' #min
    | SORT operand ';' #sort
    | SECONDMIN operand ';' #secondMin
    | SECONDMAX operand ';' #secondMax
    | MEDIAN operand ';' #median
    ;

complexop : INTERSECTION operand operand ';' #intersection
    | UNION operand operand ';' #union
    | DIFFERENCE operand operand ';' #difference
    ;

operand : array #arrayoperand
    | ID #idoperand
    ;
vardecl : ARRAY_TYPE ID ';' #vararray
    | ARRAY_TYPE ID '=' array ';' #initvararray
    | INT_TYPE ID ';' #varint
    | INT_TYPE ID '=' INT ';' #initvarint
    ;
affectation : ID '=' simpleop #affectsimpleop
    | ID '=' complexop #affectcomplexop
    | ID '=' array ';' #affectarray
    | ID '=' INT ';' #affectint
    ;
varout : PRINT ID ';'
    ;

array : '[' INT (',' INT)* ']';

/** LEXER RULES, they use UPPERCASE letters */
INT : '0' | [1-9][0-9]* ;
// Define token INT as 0 or [1-9] followed by digits
SUM : 'sum';
PROD : 'prod';
MAX : 'max';
MIN : 'min';
SORT : 'sort';
SECONDMIN : 'secondmin';
SECONDMAX : 'secondmax';
MEDIAN : 'median';
INTERSECTION : 'intersect';
UNION : 'union';
DIFFERENCE : 'difference';

ARRAY_TYPE : 'array';
INT_TYPE : 'int';
PRINT : 'print';
// IDENTIFIERS, after the keywords
ID : [a-z][a-zA-Z0-9_]*;

WS : [ \t\r\n]+ -> skip ;
// Define whitespace rule, toss it out