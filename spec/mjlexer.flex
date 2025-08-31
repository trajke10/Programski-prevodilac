package rs.ac.bg.etf.pp1;

import java_cup.runtime.Symbol;

%%

%{

	// ukljucivanje informacije o poziciji tokena
	private Symbol new_symbol(int type) {
		return new Symbol(type, yyline+1, yycolumn);
	}
	
	// ukljucivanje informacije o poziciji tokena
	private Symbol new_symbol(int type, Object value) {
		return new Symbol(type, yyline+1, yycolumn, value);
	}

%}

%cup
%line
%column

//dodato novo stanje za obradu komentara
%xstate COMMENT 

%eofval{
	return new_symbol(sym.EOF);
%eofval}

%%

" " 	{ }
"\b" 	{ }
"\t" 	{ }
"\r\n" 	{ }
"\f" 	{ }

"program"   { return new_symbol(sym.PROG, yytext()); }
"break" 		{ return new_symbol(sym.BREAK, yytext()); }
"class" 		{ return new_symbol(sym.CLASS, yytext()); }
"else" 		{ return new_symbol(sym.ELSE, yytext()); }
"const" 		{ return new_symbol(sym.CONST, yytext()); }
"if" 		{ return new_symbol(sym.IF, yytext()); }
"new" 		{ return new_symbol(sym.NEW, yytext()); }
"read" 		{ return new_symbol(sym.READ, yytext()); }
"extends" 		{ return new_symbol(sym.EXTENDS, yytext()); }
"continue" 		{ return new_symbol(sym.CONTINUE, yytext()); }
"union" 		{ return new_symbol(sym.UNION, yytext()); }
"do" 		{ return new_symbol(sym.DO, yytext()); }
"while" 		{ return new_symbol(sym.WHILE, yytext()); }
"map" 		{ return new_symbol(sym.MAP, yytext()); }
"interface" 		{ return new_symbol(sym.INTERFACE, yytext()); }
"print" 	{ return new_symbol(sym.PRINT, yytext()); }
"return" 	{ return new_symbol(sym.RETURN, yytext()); }
"void" 		{ return new_symbol(sym.VOID, yytext()); }
"*" {return new_symbol(sym.TIMES);}
"/"	{return new_symbol(sym.DIV);}
"%" {return new_symbol(sym.PER);}
"==" {return new_symbol(sym.EQEQ);}
"!=" {return new_symbol(sym.NOTEQ);}
">" {return new_symbol(sym.GR);}
">=" {return new_symbol(sym.GRE);}
"<" {return new_symbol(sym.LS);}
"<=" {return new_symbol(sym.LSE);}
"&&" {return new_symbol(sym.AND);}
"||" {return new_symbol(sym.OR);}
"++" {return new_symbol(sym.PLUSPLUS);}
"--" {return new_symbol(sym.MINUSMINUS);}
":" {return new_symbol(sym.TWODOTS);}
"." {return new_symbol(sym.DOT);}
"[" { return new_symbol(sym.LSQUARE, yytext());}
"]" { return new_symbol(sym.RSQUARE, yytext());}
"=" { return new_symbol(sym.EQUAL, yytext()); }
";" { return new_symbol(sym.SEMI, yytext()); }
"," { return new_symbol(sym.COMMA, yytext()); }
"(" { return new_symbol(sym.LPAREN, yytext()); }
")" { return new_symbol(sym.RPAREN, yytext()); }
"{" { return new_symbol(sym.LBRACE, yytext()); }
"}"	{ return new_symbol(sym.RBRACE, yytext()); }
"+" {return new_symbol(sym.PLUS);}
"-" {return new_symbol(sym.MINUS);}
"@" {return new_symbol(sym.AT);}

<YYINITIAL> "//" { yybegin(COMMENT); }
<COMMENT> .      { yybegin(COMMENT); }
<COMMENT> "\r\n" { yybegin(YYINITIAL); }

[0-9]+  { return new_symbol(sym.NUMCONST, Integer.parseInt(yytext())); }
'[ -~]'  { return new_symbol(sym.CHARCONST, yytext().substring(1,2));}
("true"|"false") { return new_symbol(sym.BOOLCONST, yytext());}
([a-z]|[A-Z])[a-zA-Z0-9_]* 	{return new_symbol (sym.IDENT, yytext()); }

. { System.err.println("Leksicka greska ("+yytext()+") u liniji "+(yyline+1)); }






