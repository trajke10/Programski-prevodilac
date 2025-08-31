package rs.ac.bg.etf.pp1;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.*;
import rs.etf.pp1.symboltable.concepts.*;
import rs.etf.pp1.symboltable.structure.SymbolDataStructure;

public class SemanticPass extends VisitorAdaptor {

	int printCallCount = 0;
	int varDeclCount = 0;
	boolean errorDetected = false;
	int nVars=0;
	Struct currType;
	char currCharValue;
	int currIntValue;
	boolean currBoolValue;
	boolean declOfArray;
	Obj currMethod;
	Struct returnTypeOfMethod;
	boolean mainDefined=false;
	int numberOfMethods=0;
	int numOfLocalVariables=0;
	
	List<Struct> listOfArgs =new LinkedList<>();
	
	private HashMap<Integer, String> types = new HashMap <Integer,String>() {{
        put(1, "int");
        put(2, "char");
        put(5, "bool");
        put(4, "set");
        put(3, "niz");
    }};
	
	Logger log = Logger.getLogger(getClass());
	private boolean returnStatement;
	private int inLoop=0;

	public void report_error(String message, SyntaxNode info) {
		errorDetected = true;
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.error(msg.toString());
	}

	public void report_info(String message, SyntaxNode info) {
		StringBuilder msg = new StringBuilder(message); 
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.info(msg.toString());
	}
	
	public boolean passed() {
		return !errorDetected;
	}
	
	@Override
	public void visit(StatementPrintExpr printExpr){
		printCallCount++;
		if(printExpr.getExpr().struct.getKind()!=Struct.Int && printExpr.getExpr().struct.getKind()!=Struct.Char &&
				printExpr.getExpr().struct.getKind()!=Struct.Bool && printExpr.getExpr().struct!=Compiler.setStruct) {
			report_error("Moguce je ispisati samo izraze tipa int, char, bool ili set",printExpr);
		}
	}

	@Override
	public void visit(StatementPrintExprWithNumconst printExpr){
		printCallCount++;
		if(printExpr.getExpr().struct.getKind()!=Struct.Int && printExpr.getExpr().struct.getKind()!=Struct.Char &&
				printExpr.getExpr().struct.getKind()!=Struct.Bool && printExpr.getExpr().struct!=Compiler.setStruct) {
			report_error("Moguce je ispisati samo izraze tipa int, char, bool ili set",printExpr);
		}
	}

	@Override
	public void visit(ProgName progName) {
		progName.obj=Tab.insert(Obj.Prog, progName.getI1(),Tab.noType);
		Tab.openScope();
	}

	@Override
	public void visit(Program program) {
		if(!mainDefined)
			report_error("Program mora da sadrzi main funkciju",null);
		Tab.chainLocalSymbols(program.getProgName().obj);
		Tab.closeScope();
	}
	
	@Override 
	public void visit(TypeIdent typeIdent) {
		Obj obj=Tab.find(typeIdent.getI1());
		if(obj==Tab.noObj) {
			report_error("Nepostojeci tip podatka: "+typeIdent.getI1(),typeIdent);
			currType=Tab.noType;
		}else if(obj.getKind()!=Obj.Type){	
			report_error("Nepostojeci tip podatka: "+typeIdent.getI1(),typeIdent);
			currType=Tab.noType;
		}else {
			currType=obj.getType();
		}
	}
	
	@Override
	public void visit(SingleConstDecl singleConstDecl) {
		
		Obj obj=Tab.find(singleConstDecl.getI1());
		if(obj!=Tab.noObj) {
			report_error("Identifikator "+singleConstDecl.getI1()+" je ponovo deklarisan",singleConstDecl);
			return;
		}
		
		Obj conObj=Tab.insert(Obj.Con,singleConstDecl.getI1(),currType);
		if(currType.getKind()==Struct.Int) {
			conObj.setAdr(currIntValue);
		}else if(currType.getKind()==Struct.Char) {
			conObj.setAdr(currCharValue);	
		}else if(currType.getKind()==Struct.Bool) {
			conObj.setAdr(currBoolValue==true ? 1:0);	
		}else {
			report_error("Identifikator ne moze imati konstantnu vrednost",singleConstDecl);
		}
	}
	
	@Override
	public void visit(MultipleConstDecl multipleConstDecl) {
		
		Obj obj=Tab.find(multipleConstDecl.getI2());
		if(obj!=Tab.noObj) {
			report_error("Identifikator "+multipleConstDecl.getI2()+" je ponovo deklarisan",multipleConstDecl);
			return;
		}
		
		Obj conObj=Tab.insert(Obj.Con,multipleConstDecl.getI2(),currType);
		if(currType.getKind()==Struct.Int) {
			conObj.setAdr(currIntValue);
		}else if(currType.getKind()==Struct.Char) {
			conObj.setAdr(currCharValue);	
		}else if(currType.getKind()==Struct.Bool) {
			conObj.setAdr(currBoolValue==true ? 1:0);	
		}else {
			report_error("Identifikator ne moze imati konstantnu vrednost",multipleConstDecl);
		}
	}
	
	@Override
	public void visit(NumConst numConst) {
		if(Tab.find("int").getType().assignableTo(currType))
			currIntValue=numConst.getN1();
		else
			report_error("Nevalidna dodela vrednosti konstanti tipa "+types.get(currType.getKind()),numConst);
	}
	
	@Override
	public void visit(CharConst charConst) {
		if(Tab.find("char").getType().assignableTo(currType))
			currCharValue=charConst.getC1().charAt(0);
		else		
			report_error("Nevalidna dodela vrednosti konstanti tipa "+types.get(currType.getKind()),charConst);
	}
	
	@Override
	public void visit(BoolConst boolConst) {
		if(Tab.find("bool").getType().assignableTo(currType))
			currBoolValue=(boolConst.getB1().equals("true")?true:false); 
		else
			report_error("Nevalidna dodela vrednosti konstanti tipa "+types.get(currType.getKind()),boolConst);	
	}
	
	@Override 
	public void visit(Squares squares) {
		declOfArray=true;
	}
	
	@Override 
	public void visit(NoSquares noSquares) {
		declOfArray=false;
	}
	
	@Override
	public void visit(VarAtTheEnd var) {
		if(currMethod==null) {
			if(nVars==65536) {
				report_error("Maksimalan broj globalnih promenljivih jeste 65536",null);
				return;
			}else {
				nVars++;
			}
		}else {
			if(numOfLocalVariables==256) {
				report_error("Maksimalan broj lokalnih promenljivih jeste 256",null);
				return;
			}else {
				numOfLocalVariables++;
			}
		}
		
		Obj obj=Tab.currentScope().findSymbol(var.getI1());
		if(obj==null) {
			if(declOfArray) {
				Tab.insert(Obj.Var,var.getI1(),new Struct(Struct.Array,currType));
			}else {
				Tab.insert(Obj.Var,var.getI1(),currType);
			}
		}else{
			report_error("Identifikator "+var.getI1()+" je ponovo deklarisan",var);
		}
	}
	
	@Override 
	public void visit(VarInTheMiddle var) {
		if(currMethod==null) {
			if(nVars==65536) {
				report_error("Maksimalan broj globalnih promenljivih jeste 65536",null);
				return;
			}else {
				nVars++;
			}
		}else {
			if(numOfLocalVariables==256) {
				report_error("Maksimalan broj lokalnih promenljivih jeste 256",null);
				return;
			}else {
				numOfLocalVariables++;
			}
		}
		
		Obj obj=Tab.currentScope().findSymbol(var.getI1());
		if(obj==null) {
			if(declOfArray) {
				Tab.insert(Obj.Var,var.getI1(),new Struct(Struct.Array,currType));
			}else {
				Tab.insert(Obj.Var,var.getI1(),currType);
			}
		}else {
			report_error("Identifikator "+var.getI1()+" je ponovo deklarisan",var);
		}
	}
	
	@Override
	public void visit(RetType retType) {
		returnTypeOfMethod=currType;
	}
	
	@Override
	public void visit(RetVoidType voidType) {
		returnTypeOfMethod=Tab.noType;
	}
	
	public void visit(MethodName methodName) {
		Obj obj=Tab.find(methodName.getI1());
		if(obj==Tab.noObj) {
			Obj newMeth=Tab.insert(Obj.Meth,methodName.getI1(),returnTypeOfMethod);
			currMethod=newMeth;
			methodName.obj=newMeth;
			Tab.openScope();
		}else{
			currMethod=obj;
			report_error("Dvostruka definicija identifikatora "+methodName.getI1(),methodName);
		}
	}
	
	@Override
	public void visit(MethodSigPars methodSig) {
		if(currMethod.getName().equals("main")) {
			report_error("main funkcija ne sme imati parametre",methodSig);
		}
		currMethod.setAdr(numberOfMethods++);
	}
	
	@Override
	public void visit(MethodSigNoPars methodSig) {
		if(currMethod.getName().equals("main")) {
			if(returnTypeOfMethod!=Tab.noType)
				report_error("main funkcija mora imati povratnu vrednost tipa void",methodSig);
			else 
				mainDefined=true;	
		}
		currMethod.setAdr(numberOfMethods++);
	}

	@Override
	public void visit(MethodDecl methodDecl) {
		if(returnTypeOfMethod!=Tab.noType && !returnStatement) {
			report_error("Mora postojati return iskaz tipa "+types.get(currMethod.getType().getKind())+" za funkciju "+currMethod.getName(),methodDecl);
		}
		returnStatement=false;
		Tab.chainLocalSymbols(currMethod);
		currMethod=null;
		Tab.closeScope();
	}
	
	@Override
	public void visit(MethodParAtTheEnd par) {
		Obj obj=Tab.find(par.getI2());
		if(obj==Tab.noObj || obj.getLevel()!=1) {
			if(declOfArray) {
				Tab.insert(Obj.Var,par.getI2(),new Struct(Struct.Array,currType));
			}else {
				Tab.insert(Obj.Var,par.getI2(),currType);
			}
			obj.setFpPos(1);
			currMethod.setLevel(currMethod.getLevel()+1);
		}else {
			report_error("Dvostruka deklaracija formalnog parametra "+par.getI2(), par);
		}
	}
	
	@Override 
	public void visit(MethodParInTheMiddle par) {
		Obj obj=Tab.find(par.getI3());
		if(obj==Tab.noObj || obj.getLevel()!=1) {
			if(declOfArray) {
				Tab.insert(Obj.Var,par.getI3(),new Struct(Struct.Array,currType));
			}else {
				Tab.insert(Obj.Var,par.getI3(),currType);
			}
			obj.setFpPos(1);
			currMethod.setLevel(currMethod.getLevel()+1);
		}else{
			report_error("Dvostruka deklaracija formalnog parametra "+par.getI3(), par);
		}
	}
	
	@Override 
	public void visit(FactorSubMinus factor) {
		if(!factor.getFactorS().struct.equals(Tab.intType)) {
			report_error("Operator - ne moze biti primenjen na tip "+types.get(factor.getFactorS().struct.getKind()),factor);
			factor.struct=Tab.noType;
		} else {
			factor.struct=Tab.intType;
		}
	}
	
	@Override 
	public void visit(FactorSubPos factor) {
		factor.struct=factor.getFactorS().struct;
	}
	
	@Override
	public void visit(DesignatorIdent ident) {
		ident.obj=Tab.currentScope().findSymbol(ident.getI1());
		if(ident.obj==null) {
			ident.obj=Tab.find(ident.getI1());
		}
		if(ident.obj==Tab.noObj)
			report_error("Nepoznati identifikator "+ident.getI1(),ident);
	}
	
	@Override
	public void visit(DesignatorExpr expr) {
		if(!expr.getExpr().struct.equals(Tab.intType)) {
			report_error("Izraz unutar [ ] mora biti tipa int", expr);
			expr.obj=Tab.noObj;
		}else {
			if(expr.getArrayName().obj==Tab.noObj) {
				expr.obj=Tab.noObj;
			}else {
				expr.obj=new Obj(Obj.Elem,expr.getArrayName().obj.getName()+"[i]",expr.getArrayName().obj.getType().getElemType());
			}
		}
	}
	
	@Override 
	public void visit(ArrayName arrName) {
		arrName.obj=Tab.currentScope().findSymbol(arrName.getI1());
		if(arrName.obj==null) {
			arrName.obj=Tab.find(arrName.getI1());
		}
		if(arrName.obj==Tab.noObj) {
			report_error("Nepoznati identifikator "+arrName.getI1(),arrName);
			return;
		}
		if(arrName.obj.getType().getKind()!=Struct.Array || arrName.obj.getType()==Compiler.setStruct) {
			report_error(arrName.obj.getName()+" nije niz", arrName);
			arrName.obj=Tab.noObj;
		}else {
			arrName.obj=arrName.obj; //nepotrebno
		}
	}
	
	@Override
	public void visit(FactorDesignator factor) {
		factor.struct=factor.getDesignator().obj.getType();
	}
	
	@Override
	public void visit(FactorDesignatorActPars factor) {
	
		if(factor.getDesignator().obj.getKind()!=Obj.Meth) {
			report_error("Ne postoji funkcija "+factor.getDesignator().obj.getName()+" koja je pozvana",factor);
			factor.struct=Tab.noType;
		}else {
			
			if(factor.getDesignator().obj.getLevel()!=listOfArgs.size()) {
				report_error("Netacan broj argumenata za poziv funkcije "+factor.getDesignator().obj.getName()+
						": "+listOfArgs.size()+" umesto "+ factor.getDesignator().obj.getLevel(),factor);
				factor.struct=Tab.noType;
			}else {
			
				Collection<Obj> locals= factor.getDesignator().obj.getLocalSymbols();
				for(int i=0;i<factor.getDesignator().obj.getLevel();i++) {
					if(!listOfArgs.get(i).assignableTo(((Obj)(locals.toArray()[i])).getType()) || 
						listOfArgs.get(i)==Compiler.setStruct && ((Obj)(locals.toArray()[i])).getType()!=Compiler.setStruct ||
						listOfArgs.get(i)!=Compiler.setStruct && ((Obj)(locals.toArray()[i])).getType()==Compiler.setStruct) {
						report_error("Ne poklapa se tip argumenta na poziciji "+i,factor);
						factor.struct=Tab.noType;
						return;
					}
				}
			
			}
			
			listOfArgs.clear();
			factor.struct=factor.getDesignator().obj.getType();
		
		}
		
	}
	
	@Override
	public void visit(FactorDesignatorNoActPars factor) {
		if(factor.getDesignator().obj.getKind()!=Obj.Meth) {
			report_error("Ne postoji funkcija "+factor.getDesignator().obj.getName()+" koja je pozvana",factor);
			factor.struct=Tab.noType;
		}else {
			if(factor.getDesignator().obj.getLevel()>0) {
				report_error("Funkcija "+factor.getDesignator().obj.getName()+" zahteva "+factor.getDesignator().obj.getLevel()+" parametra",factor);
			}
			factor.struct=factor.getDesignator().obj.getType();
		}
	}
	
	@Override
	public void visit(FactorNumconst facNumCon) {
		facNumCon.struct=Tab.intType;
	}
	
	@Override
	public void visit(FactorCharconst facCharCon) {
		facCharCon.struct=Tab.charType;
	}

	@Override
	public void visit(FactorBoolconst facBoolCon) {
		facBoolCon.struct=Tab.find("bool").getType();
	}
	
	@Override
	public void visit(FactorNewExpr factor) {
		if(!factor.getExpr().struct.equals(Tab.intType)) {
			report_error("Izraz unutar [ ] mora biti tipa int", factor);
			factor.struct=Tab.noType;
		}else {
			if(currType==Compiler.setStruct)
				factor.struct=currType;
			else
				factor.struct=new Struct(Struct.Array,currType);
		}
	}
	
	@Override
	public void visit(FactorExpr factor) {
		factor.struct=factor.getExpr().struct;
	}
	
	@Override
	public void visit(TermFactor term) {
		term.struct=term.getFactor().struct;
	}
	
	@Override
	public void visit(TermMulopFactor term) {
		if(!term.getTerm().struct.equals(Tab.intType) || !term.getFactor().struct.equals(Tab.intType)) {
			report_error("Cinioci proizvoda moraju biti tipa int",term);
			term.struct=Tab.noType;
		}else {
			term.struct=Tab.intType;
		}
	}
	
	@Override
	public void visit(NoAddopOptional addop) {
		addop.struct=addop.getTerm().struct;
	}
	
	@Override
	public void visit(AddopOptionalAdd addop) {
		if(!addop.getTerm().struct.equals(Tab.intType) || !addop.getAddopOptional().struct.equals(Tab.intType)) {
			report_error("Operandi sabiranja moraju biti tipa int",addop);
			addop.struct=Tab.noType;
		}else {
			addop.struct=Tab.intType;
		}
	}
	
	@Override
	public void visit(ExprAdd expr) {
		expr.struct=expr.getAddopOptional().struct;
	}
	
	@Override
	public void visit(ExprMap expr) {
		if(expr.getDesignator().obj.getKind()==Obj.Meth && expr.getDesignator().obj.getLevel()==1 
			&& ((Obj)(expr.getDesignator().obj.getLocalSymbols().toArray()[0])).getType().equals(Tab.intType)
			&& expr.getDesignator().obj.getType().equals(Tab.intType)) {
			//levi Designator je dobar
			if(expr.getDesignator1().obj.getType()!=Compiler.setStruct &&
				expr.getDesignator1().obj.getType().getKind()==Struct.Array && expr.getDesignator1().obj.getType().getElemType().equals(Tab.intType)) {
				//desni Designator je dobar
				expr.struct=Tab.intType;
			}else {
				report_error("Drugi operand operatora MAP morati biti niz celobrojnih vrednosti",expr);
				expr.struct=Tab.noType;
			}
		}else {
			report_error("Prvi operand operatora MAP mora biti funkcija sa povratnom vrednoscu int \n"
					+ "i tacno jednim parametrom tipa int",expr);
		}
	}
	
	@Override
	public void visit(CondFactExpr condFact) {
		if(condFact.getExpr().struct.getKind()!=Struct.Bool) {
			report_error("Izraz u uslovu mora biti tipa bool",condFact);
			condFact.struct=Tab.noType;
		}else {
			condFact.struct=new Struct(Struct.Bool);
		}
	}
	
	@Override 
	public void visit(CondFactCompareExpr condFact) {
		if(condFact.getExpr().struct.compatibleWith(condFact.getExpr1().struct)) {
			if((condFact.getExpr().struct.getKind()==Struct.Array || condFact.getExpr1().struct.getKind()==Struct.Array)
				&& (!(condFact.getRelop() instanceof RelopEqEq) && !(condFact.getRelop() instanceof RelopNotEq))){
				report_error("Za poredjenje nizova je dozvoljeno koristiti samo operatore == i !=",condFact);
				condFact.struct=Tab.noType;
			}else {
				condFact.struct=new Struct(Struct.Bool);
			}
		}else{
			report_error("Izrazi u uslovu nisu kompatibilni za poredjenje",condFact);
			condFact.struct=Tab.noType;
		}
			
	}
	
	@Override
	public void visit(CondTermCondFact condTerm) {
		condTerm.struct=condTerm.getCondFact().struct;
	}
	
	@Override
	public void visit(CondTermCondTermAndCondFact condTerm) {
		condTerm.struct=condTerm.getCondFact().struct;
	}
	
	@Override
	public void visit(StatementRetWithExpr stmRet) {
		if(returnTypeOfMethod==Tab.noType) {
			report_error("Za void funkciju return iskaz ne sme imati izraz",stmRet);
		}
		else if(!stmRet.getExpr().struct.equals(returnTypeOfMethod)) {
			report_error("Neodgovarajuci tip povratne vrednosti",stmRet);
		}else {
			returnStatement=true;
		}
	}
	
	@Override 
	public void visit(StatementRead stmRead) {
		if(stmRead.getDesignator().obj.getKind()!=Obj.Var && stmRead.getDesignator().obj.getKind()!=Obj.Elem) {
			report_error("Read prihvata samo promenljive i elemente niza kao argument",stmRead);
		}else if(stmRead.getDesignator().obj.getType()!=Tab.intType && 
				stmRead.getDesignator().obj.getType()!=Tab.charType && stmRead.getDesignator().obj.getType().getKind()!=Struct.Bool) {
			report_error("Tip argumenta read iskaza mora biti tipa int, char ili bool",stmRead);
		}
	}
	
	@Override
	public void visit(Do d) {
		inLoop++;
	}
	
	@Override
	public void visit(StatementDoWhile stm) {
		inLoop--;
	}
	@Override
	public void visit(StatementDoWhileCond stm) {
		inLoop--;
	}@Override
	public void visit(StatementDoWhileCondDesignator stm) {
		inLoop--;
	}
	
	@Override
	public void visit(StatementContinue stm) {
		if(inLoop==0) {
			report_error("Continue van do-while bloka nije dozvoljen",stm);
		}
	}
	
	@Override 
	public void visit(StatementBreak stm) {
		if(inLoop==0) {
			report_error("Break van do-while bloka nije dozvoljen",stm);
		}
	}
	
	@Override
	public void visit(DesignatorStatementAsSetop des) {
		if(des.getDesignator().obj.getType()!=Tab.find("set").getType()) {
			report_error("Identifikator "+des.getDesignator().obj.getName()+" nije tipa set",des);
			des.obj=Tab.noObj;
			return;
		}
		if(des.getDesignator1().obj.getType()!=Tab.find("set").getType()) {
			report_error("Identifikator "+des.getDesignator1().obj.getName()+" nije tipa set",des);
			des.obj=Tab.noObj;
			return;
		}
		if(des.getDesignator2().obj.getType()!=Tab.find("set").getType()) {
			report_error("Identifikator "+des.getDesignator2().obj.getName()+" nije tipa set",des);
			des.obj=Tab.noObj;
			return;
		}
	}
	
	@Override
	public void visit(DesignatorStatementDesStmOpt des) {
		
		if(des.getDesignatorStmOption() instanceof DesignatorStmOptionMinusMinus || des.getDesignatorStmOption() instanceof DesignatorStmOptionPlusPlus) {
			if(des.getDesignator().obj.getKind()!=Obj.Var && des.getDesignator().obj.getKind()!=Obj.Elem) {
				report_error("Nedozvoljena upotreba operatora ++/--",des);
				des.obj=Tab.noObj;
			}
			if(des.getDesignator().obj.getType()!=Tab.intType) {
				report_error("Identifikator "+des.getDesignator().obj.getName()+" mora biti tipa int",des);	
				des.obj=Tab.noObj;
			}
		}else if(des.getDesignatorStmOption() instanceof DesignatorStmOptionNoActPars || des.getDesignatorStmOption() instanceof DesignatorStmOptionActPars) {
			
			if(des.getDesignator().obj.getKind()!=Obj.Meth) {
				report_error("Ne postoji funkcija "+des.getDesignator().obj.getName()+" koja je pozvana",des);
				des.obj=Tab.noObj;
			}else{
			
				if(des.getDesignatorStmOption() instanceof DesignatorStmOptionNoActPars && des.getDesignator().obj.getLevel()>0) {
				
					report_error("Funkcija "+des.getDesignator().obj.getName()+" zahteva "+des.getDesignator().obj.getLevel()+" parametra",des);
					des.obj=Tab.noObj;
				
				}else if(des.getDesignatorStmOption() instanceof DesignatorStmOptionActPars) {
					
					if(des.getDesignator().obj.getLevel()!=listOfArgs.size()) {
						report_error("Netacan broj argumenata za poziv funkcije "+des.getDesignator().obj.getName()+
								": "+listOfArgs.size()+" umesto "+ des.getDesignator().obj.getLevel(),des);
						des.obj=Tab.noObj;
					}else {
					
						Collection<Obj> locals= des.getDesignator().obj.getLocalSymbols();
						for(int i=0;i<des.getDesignator().obj.getLevel();i++) {
							if(!listOfArgs.get(i).assignableTo(((Obj)(locals.toArray()[i])).getType()) ||
								listOfArgs.get(i)==Compiler.setStruct && ((Obj)(locals.toArray()[i])).getType()!=Compiler.setStruct ||
								listOfArgs.get(i)!=Compiler.setStruct && ((Obj)(locals.toArray()[i])).getType()==Compiler.setStruct) {
								
								report_error("Ne poklapa se tip argumenta na poziciji "+i,des);
								des.obj=Tab.noObj;
								return;
							}
						}
					
					}
				
				}
			}
			listOfArgs.clear();
		}else if(des.getDesignatorStmOption() instanceof DesignatorStmOptionAsExpr) {
			if(des.getDesignator().obj.getKind()!=Obj.Var && des.getDesignator().obj.getKind()!=Obj.Elem) {
				report_error("Dodela vrednosti je dozvoljena samo promenljivoj ili elementu niza",des);
				des.obj=Tab.noObj;
				return;
			}
			if(!des.getDesignatorStmOption().obj.getType().assignableTo(des.getDesignator().obj.getType()) || 
				des.getDesignatorStmOption().obj.getType()==Compiler.setStruct && des.getDesignator().obj.getType()!=Compiler.setStruct ||
				des.getDesignatorStmOption().obj.getType()!=Compiler.setStruct && des.getDesignator().obj.getType()==Compiler.setStruct) {
				
				report_error("Nije moguce izvrsiti dodelu zbog nekompatibilnosti tipova",des);
				des.obj=Tab.noObj;
			}
		}
	}
	
	@Override
	public void visit(DesignatorStmOptionAsExpr des) {
		//bitan je samo struct deo
		des.obj=new Obj(Obj.Var,"",des.getExpr().struct);
	}
	
	@Override
	public void visit(ActParsSingleExpr actPars) {
		listOfArgs.add(actPars.getExpr().struct);
	}
	
	@Override 
	public void visit(ActParsMultipleExpr actPars) {
		listOfArgs.add(actPars.getExpr().struct);
	}
	
	@Override
	public void visit(SingleFactor sf) {
		sf.struct=sf.getFactorAt().struct; //uvek int jer se proverava u FactorAt
	}
	
	@Override
	public void visit(MultipleFactors mf) {
		mf.struct=mf.getFactorAt().struct; //uvek int jer se proverava u FactorAt
	}
}
