package rs.ac.bg.etf.pp1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Collection;

import org.apache.log4j.Logger;
import org.apache.log4j.xml.DOMConfigurator;

import java_cup.runtime.Symbol;
import rs.ac.bg.etf.pp1.ast.Program;
import rs.ac.bg.etf.pp1.ast.SyntaxNode;
import rs.ac.bg.etf.pp1.util.Log4JUtils;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.*;
import rs.etf.pp1.symboltable.structure.HashTableDataStructure;

public class Compiler {
	
	public static Struct setStruct;

	static {
		DOMConfigurator.configure(Log4JUtils.instance().findLoggerConfigFile());
		Log4JUtils.instance().prepareLogFile(Logger.getRootLogger());
	}
	
	public static void main(String[] args) throws Exception {
		Logger log = Logger.getLogger(Compiler.class);
		if (args.length < 2) {
			log.error("Not enough arguments supplied! Usage: MJParser <source-file> <obj-file> ");
			return;
		}
		
		File sourceCode = new File(args[0]);
		if (!sourceCode.exists()) {
			log.error("Source file [" + sourceCode.getAbsolutePath() + "] not found!");
			return;
		}
			
		log.info("Compiling source file: " + sourceCode.getAbsolutePath());
		
		try (BufferedReader br = new BufferedReader(new FileReader(sourceCode))) {
			Yylex lexer = new Yylex(br);
			MJParser p = new MJParser(lexer);
	        Symbol s = p.parse();  //pocetak parsiranja
	        Program prog = (Program)(s.value);
	        
	        log.info(prog.toString(""));
	        
	        if (p.errorDetected) {
	        	log.error("Parsiranje NIJE uspesno zavrseno!");
	        	return;
	        }
	        
			Tab.init(); // Universe scope
			
			Struct boolType=new Struct(Struct.Bool);
			Obj boolObj=Tab.insert(Obj.Type,"bool", boolType);
		    boolObj.setAdr(-1);
		    boolObj.setLevel(-1);
		    
		    setStruct=new Struct(Struct.Array,Tab.intType);
		    Obj setObj=Tab.insert(Obj.Type,"set",setStruct);
		    setObj.setAdr(-1);
		    setObj.setLevel(-1);
		    
		    Obj addMeth=Tab.insert(Obj.Meth,"add",Tab.noType);
		    addMeth.setAdr(0);
		    addMeth.setLevel(2);
		    HashTableDataStructure params=new HashTableDataStructure();
		    params.insertKey(new Obj(Obj.Var,"a",setStruct,0,1));
		    params.insertKey(new Obj(Obj.Var,"b",Tab.intType,1,1));
		    addMeth.setLocals(params);
		    
		    Obj addAllMeth=Tab.insert(Obj.Meth,"addAll",Tab.noType);
		    addAllMeth.setAdr(0);
		    addAllMeth.setLevel(2);
		    HashTableDataStructure params2=new HashTableDataStructure();
		    params2.insertKey(new Obj(Obj.Var,"a",setStruct,0,1));
		    params2.insertKey(new Obj(Obj.Var,"b",new Struct(Struct.Array,Tab.intType),1,1));
		    addAllMeth.setLocals(params2);

		    SemanticPass semanticCheck = new SemanticPass();
			prog.traverseBottomUp(semanticCheck);
			
			Tab.dump();
	       
	        if (semanticCheck.passed()) {
	        	
	        	// Code generation...
	        	File objFile = new File(args[1]);
	        	log.info("Generating bytecode file: " + objFile.getAbsolutePath());
	        	if (objFile.exists())
	        		objFile.delete();
	        	CodeGenerator codeGenerator = new CodeGenerator();
	        	prog.traverseBottomUp(codeGenerator);
	        	Code.dataSize = semanticCheck.nVars;
	        	Code.mainPc = codeGenerator.getMainPc();
	        	Code.write(new FileOutputStream(objFile));
	        	
	        	log.info("Generisanje uspesno zavrseno!");
		       
	        }
	        else {
	        	log.error("Semanticka analiza NIJE uspesno zavrsena!");
	        }
	        
		}
	}
}