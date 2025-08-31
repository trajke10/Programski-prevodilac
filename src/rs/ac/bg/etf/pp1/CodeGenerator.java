package rs.ac.bg.etf.pp1;

import java.util.LinkedList;
import java.util.List;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class CodeGenerator extends VisitorAdaptor {
	
	private int mainPc=0;
	
	private int patchAdr=-1;
	
	private boolean inCondition=false;

	private boolean and=false;
	
	private static final int eq=0, ne=1, lt=2, le=3, gt=4, ge=5, norelop=6;
	
	private int relop=norelop;
	
	private List<List<Integer>> patchesNotCond =new LinkedList<>();
	private List<List<Integer>> patchesCond =new LinkedList<>();
	
	private List<Integer> currPatchesNotCond=null;
	private List<Integer> currPatchesCond=null;
	
	private List<Integer> doAddresses=new LinkedList<>();
	private int doAddr;
	
	private List<List<Integer>> contAddresses=new LinkedList<>();
	private List<Integer> currContAddresses=null;

	private List<List<Integer>> breakAddresses=new LinkedList<>();
	private List<Integer> currBreakAddresses=null;
	
	private void createUniverseMethods() {
		Obj chr=Tab.find("chr");
		Obj ord=Tab.find("ord");
		chr.setAdr(Code.pc);
		ord.setAdr(Code.pc);
		
		Code.put(Code.enter);
		Code.put(1);
		Code.put(1);
		Code.put(Code.load_n);
		Code.put(Code.exit);
		Code.put(Code.return_);
		
		Obj arr=Tab.find("len");
		arr.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(1);
		Code.put(1);
		Code.put(Code.load_n);
		Code.put(Code.arraylength);
		Code.put(Code.exit);
		Code.put(Code.return_);
		
		Obj add=Tab.find("add");
		add.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(2);
		Code.put(2);
		Code.put(Code.load_n);
		Code.loadConst(1);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.dup);
		Code.loadConst(1);
		Code.put(Code.aload);
		Code.put(Code.load_1);
		Code.putFalseJump(Code.ne,Code.pc+38);
		Code.put(Code.dup_x1);
		Code.put(Code.dup_x2);
		Code.loadConst(0);
		Code.put(Code.aload);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.dup_x1);
		Code.putFalseJump(Code.ge,Code.pc+9);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.put(Code.dup_x2);
		Code.putJump(Code.pc-18);
		Code.put(Code.dup);
		Code.put(Code.load_n);
		Code.put(Code.arraylength);
		Code.putFalseJump(Code.lt,Code.pc+15);
		Code.put(Code.load_1);
		Code.put(Code.astore);
		Code.put(Code.dup);
		Code.loadConst(0);
		Code.put(Code.dup_x1);
		Code.put(Code.aload);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.put(Code.astore);
		Code.putJump(Code.pc+6);
		Code.put(Code.pop);
		Code.put(Code.pop);
		Code.put(Code.pop);
		
		Code.put(Code.exit);
		Code.put(Code.return_);
		
		Obj addAll=Tab.find("addAll");
		addAll.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(2);
		Code.put(2);
		Code.put(Code.load_1);
		Code.loadConst(0);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.dup);
		Code.loadConst(0);
		Code.put(Code.aload);
		Code.put(Code.load_n);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.call);
		Code.put2(Tab.find("add").getAdr()-(Code.pc-1));
		Code.put(Code.dup_x1);
		Code.put(Code.dup_x2);
		Code.put(Code.arraylength);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.put(Code.dup_x1);
		Code.putFalseJump(Code.gt,Code.pc+7);
		Code.put(Code.dup_x2);
		Code.putJump(Code.pc-19);
		Code.put(Code.pop);
		Code.put(Code.pop);
		Code.put(Code.pop);
		
		Code.put(Code.exit);
		Code.put(Code.return_);
		
	}
	
	public CodeGenerator() {
		createUniverseMethods();
	}

	private int contAddr;
	
	public int getMainPc() {
		return mainPc;
	}
	
	@Override 
	public void visit(MethodName name) {
		name.obj.setAdr(Code.pc); //da bi se vrsio skok na njen pocetak kad se pozove
		if(name.obj.getName().equals("main"))
			mainPc=Code.pc;
		Code.put(Code.enter);
		Code.put(name.obj.getLevel());
		Code.put(name.obj.getLocalSymbols().size());
	}
	
	@Override
	public void visit(MethodDecl decl) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(FactorNumconst num) {
		Code.loadConst(num.getN1());
	}
	
	@Override
	public void visit(FactorCharconst ch) {
		
		Code.loadConst(ch.getC1().charAt(0));
	}
	
	@Override
	public void visit(StatementPrintExpr stm) {
		if(stm.getExpr().struct.equals(Tab.charType)) {
			Code.loadConst(0);
			Code.put(Code.bprint);
		}else if(stm.getExpr().struct==Compiler.setStruct) {
			Code.put(Code.dup);
			Code.loadConst(0);
			Code.put(Code.aload);
			Code.loadConst(0);
			Code.putFalseJump(Code.eq,Code.pc+13);
			Code.loadConst(' ');
			Code.loadConst(0);
			Code.put(Code.bprint);
			Code.putJump(Code.pc+38);
			
			Code.loadConst(1);
			Code.put(Code.dup_x1);
			Code.put(Code.pop);
			Code.put(Code.dup);
			Code.loadConst(1);
			Code.put(Code.aload);
			Code.loadConst(0);
			Code.put(Code.print);
			Code.loadConst(' ');
			Code.loadConst(0);
			Code.put(Code.bprint);
			Code.put(Code.dup_x1);
			Code.put(Code.dup_x2);
			Code.loadConst(0);
			Code.put(Code.aload);
			Code.loadConst(1);
			Code.put(Code.add);
			Code.put(Code.dup_x1);
			Code.put(Code.pop);
			Code.loadConst(1);
			Code.put(Code.add);
			Code.put(Code.dup_x1);
			Code.putFalseJump(Code.gt,Code.pc+7);
			Code.put(Code.dup_x2);
			Code.putJump(Code.pc-25);
			Code.put(Code.pop);
			Code.put(Code.pop);
			Code.put(Code.pop);
		}else { 
			Code.loadConst(0);
			Code.put(Code.print);
		}
	}
	
	@Override
	public void visit(StatementPrintExprWithNumconst stm) {
		if(stm.getExpr().struct.equals(Tab.charType)) {
			Code.loadConst(stm.getN2());
			Code.put(Code.bprint);
		}else if(stm.getExpr().struct==Compiler.setStruct) {
			Code.put(Code.dup);
			Code.loadConst(0);
			Code.put(Code.aload);
			Code.loadConst(0);
			Code.putFalseJump(Code.eq,Code.pc+13);
			Code.loadConst(' ');
			Code.loadConst(0);
			Code.put(Code.bprint);
			Code.putJump(Code.pc+38);
			
			Code.loadConst(1);
			Code.put(Code.dup_x1);
			Code.put(Code.pop);
			Code.put(Code.dup);
			Code.loadConst(1);
			Code.put(Code.aload);
			Code.loadConst(0);
			Code.put(Code.print);
			Code.loadConst(' ');
			Code.loadConst(0);
			Code.put(Code.bprint);
			Code.put(Code.dup_x1);
			Code.put(Code.dup_x2);
			Code.loadConst(0);
			Code.put(Code.aload);
			Code.loadConst(1);
			Code.put(Code.add);
			Code.put(Code.dup_x1);
			Code.put(Code.pop);
			Code.loadConst(1);
			Code.put(Code.add);
			Code.put(Code.dup_x1);
			Code.putFalseJump(Code.gt,Code.pc+7);
			Code.put(Code.dup_x2);
			Code.putJump(Code.pc-25);
			Code.put(Code.pop);
			Code.put(Code.pop);
			Code.put(Code.pop);
		}else{
			Code.loadConst(stm.getN2());
			Code.put(Code.print);
		}
	}
	
	@Override
	public void visit(StatementRead stm) {	
		if(stm.getDesignator().obj.getType().equals(Tab.charType))
			Code.put(Code.bread);
		else
			Code.put(Code.read);
		Code.store(stm.getDesignator().obj);
	}
	
	@Override
	public void visit(AddopOptionalAdd add) {
		if(add.getAddop() instanceof AddopPlus)
			Code.put(Code.add);
		else
			Code.put(Code.sub);
	}
	
	@Override 
	public void visit(TermMulopFactor mul) {
		if(mul.getMulop() instanceof MulopTimes)
			Code.put(Code.mul);
		else if(mul.getMulop() instanceof MulopDiv)
			Code.put(Code.div);
		else
			Code.put(Code.rem);	
	}
	
	@Override
	public void visit(FactorBoolconst bo) {
		Code.loadConst(bo.getB1().equals("true")?1:0);
	}
	
	@Override
	public void visit(FactorDesignator facDes) {	
		Code.load(facDes.getDesignator().obj);
	}
	
	
	@Override 
	public void visit(ArrayName arrName) {
		Code.load(arrName.obj);
	}
	
	@Override 
	public void visit(DesignatorStatementDesStmOpt des) {
		if(des.getDesignatorStmOption() instanceof DesignatorStmOptionAsExpr) {
			Code.store(des.getDesignator().obj);
		}else if(des.getDesignatorStmOption() instanceof DesignatorStmOptionPlusPlus) {
			if(des.getDesignator().obj.getKind()==Obj.Elem) 
				Code.put(Code.dup2);
			Code.load(des.getDesignator().obj);
			Code.loadConst(1);
			Code.put(Code.add);
			Code.store(des.getDesignator().obj);
		}else if(des.getDesignatorStmOption() instanceof DesignatorStmOptionMinusMinus) {
			if(des.getDesignator().obj.getKind()==Obj.Elem) 
				Code.put(Code.dup2);
			Code.load(des.getDesignator().obj);
			Code.loadConst(1);
			Code.put(Code.sub);
			Code.store(des.getDesignator().obj);
		}else if(des.getDesignatorStmOption() instanceof DesignatorStmOptionNoActPars || des.getDesignatorStmOption() instanceof DesignatorStmOptionActPars) {
			Code.put(Code.call);
			Code.put2(des.getDesignator().obj.getAdr()-(Code.pc-1));
			if(!des.getDesignator().obj.getType().equals(Tab.noType)) {
				Code.put(Code.pop);
			}
		}
	}
	
	@Override
	public void visit(FactorDesignatorActPars fac) {
		Code.put(Code.call);
		Code.put2(fac.getDesignator().obj.getAdr()-(Code.pc-1));
	}
	
	@Override
	public void visit(FactorDesignatorNoActPars fac) {
		Code.put(Code.call);
		Code.put2(fac.getDesignator().obj.getAdr()-(Code.pc-1));
	}
	
	@Override
	public void visit(FactorSubMinus fac) {
		Code.put(Code.neg);
	}
	
	@Override
	public void visit(FactorNewExpr fac) {
		if(((TypeIdent)fac.getType()).getI1().equals("set")) {
			Code.loadConst(1);
			Code.put(Code.add);
		}
		Code.put(Code.newarray);
		if(((TypeIdent)fac.getType()).getI1().equals("char")) {
			Code.put(0);
		}else {
			Code.put(1);
		}
	}
	
	@Override
	public void visit(StatementRet ret) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(StatementRetWithExpr ret) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	
	@Override
	public void visit(If if_) {
		currPatchesNotCond=new LinkedList<>();
		patchesNotCond.add(currPatchesNotCond);
		currPatchesCond=new LinkedList<>();
		patchesCond.add(currPatchesCond);
	}
	
	@Override
	public void visit(CondTermCondFact cond) {
		currPatchesCond.add(Code.pc+1);
		Code.putJump(0);
		for(int p:currPatchesNotCond) {
			Code.fixup(p);
		}
		currPatchesNotCond.clear();
	}

	@Override
	public void visit(CondFactExpr cond) {
		Code.loadConst(1);
		currPatchesNotCond.add(Code.pc+1);
		Code.putFalseJump(Code.eq,0);
	}
	
	@Override
	public void visit(CondFactCompareExpr cond) {
		if(cond.getRelop() instanceof RelopEqEq) {
			currPatchesNotCond.add(Code.pc+1);
			Code.putFalseJump(Code.eq,0);
		}else if(cond.getRelop() instanceof RelopNotEq) {
			currPatchesNotCond.add(Code.pc+1);
			Code.putFalseJump(Code.ne,0);
		}else if(cond.getRelop() instanceof RelopGr) {
			currPatchesNotCond.add(Code.pc+1);
			Code.putFalseJump(Code.gt,0);
		}else if(cond.getRelop() instanceof RelopGre) {
			currPatchesNotCond.add(Code.pc+1);
			Code.putFalseJump(Code.ge,0);
		}else if(cond.getRelop() instanceof RelopLs) {
			currPatchesNotCond.add(Code.pc+1);
			Code.putFalseJump(Code.lt,0);
		}else if(cond.getRelop() instanceof RelopLse) {
			currPatchesNotCond.add(Code.pc+1);
			Code.putFalseJump(Code.le,0);
		}
	}
	
	@Override 
	public void visit(ConditionClose cond) {
		currPatchesNotCond.add(Code.pc+1);
		Code.putJump(0);
		
		for(Integer p:currPatchesCond)
			Code.fixup(p);
		currPatchesCond.clear();
	}
	
	@Override
	public void visit(Else else_) {
		currPatchesCond.add(Code.pc+1);
		Code.putJump(0);
		
		for(Integer p:currPatchesNotCond)
			Code.fixup(p);
		
	}
	
	@Override
	public void visit(ConditionalBranchingWithoutElse cont) {
		for(Integer p:currPatchesNotCond)
			Code.fixup(p);
		
		patchesCond.remove(currPatchesCond);
		if(patchesCond.size()>0)
			currPatchesCond=patchesCond.get(patchesCond.size()-1);
		
		patchesNotCond.remove(currPatchesNotCond);
		if(patchesNotCond.size()>0)
			currPatchesNotCond=patchesNotCond.get(patchesNotCond.size()-1);
	}
	
	@Override
	public void visit(ConditionalBranchingWithElse cont) {
		for(Integer p:currPatchesCond)
			Code.fixup(p);
		
		patchesCond.remove(currPatchesCond);
		if(patchesCond.size()>0)
			currPatchesCond=patchesCond.get(patchesCond.size()-1);
		
		patchesNotCond.remove(currPatchesNotCond);
		if(patchesNotCond.size()>0)
			currPatchesNotCond=patchesNotCond.get(patchesNotCond.size()-1);
	}

	@Override
	public void visit(Do d) {
		doAddr=Code.pc;
		doAddresses.add(doAddr);
		currPatchesNotCond=new LinkedList<>();
		patchesNotCond.add(currPatchesNotCond);
		currPatchesCond=new LinkedList<>();
		patchesCond.add(currPatchesCond);
		currContAddresses=new LinkedList<>();
		contAddresses.add(currContAddresses);
		currBreakAddresses=new LinkedList<>();
		breakAddresses.add(currBreakAddresses);
	}
	
	@Override
	public void visit(StatementDoWhileCond stm) {
		
		Code.putJump(Code.pc+6);
		
		for(Integer p:currPatchesCond)
			Code.fixup(p);
		
		Code.putJump(doAddr);
		
		for(int p:currBreakAddresses) {
			Code.fixup(p);
		}
		
		breakAddresses.remove(currBreakAddresses);
		if(breakAddresses.size()>0)
			currBreakAddresses=breakAddresses.get(breakAddresses.size()-1);
		
		doAddresses.remove((Integer)doAddr);
		if(doAddresses.size()>0)
			doAddr=doAddresses.get(doAddresses.size()-1);
		
		patchesCond.remove(currPatchesCond);
		if(patchesCond.size()>0)
			currPatchesCond=patchesCond.get(patchesCond.size()-1);
		patchesNotCond.remove(currPatchesNotCond);
		if(patchesNotCond.size()>0)
			currPatchesNotCond=patchesNotCond.get(patchesNotCond.size()-1);
	}
	
	@Override
	public void visit(StatementDoWhile stm) {
		
		Code.putJump(doAddr);
		
		doAddresses.remove((Integer)doAddr);
		if(doAddresses.size()>0)
			doAddr=doAddresses.get(doAddresses.size()-1);
		
		for(int p:currBreakAddresses)
			Code.fixup(p);
		
		breakAddresses.remove(currBreakAddresses);
		if(breakAddresses.size()>0)
			currBreakAddresses=breakAddresses.get(breakAddresses.size()-1);
		
		patchesCond.remove(currPatchesCond);
		if(patchesCond.size()>0)
			currPatchesCond=patchesCond.get(patchesCond.size()-1);
		
		patchesNotCond.remove(currPatchesNotCond);
		if(patchesNotCond.size()>0)
			currPatchesNotCond=patchesNotCond.get(patchesNotCond.size()-1);
	}
	
	@Override
	public void visit(DoWhileComma comma) {
		currPatchesNotCond.add(Code.pc+1);
		Code.putJump(0);
		for(Integer p:currPatchesCond)
			Code.fixup(p);
	}
	
	@Override
	public void visit(StatementDoWhileCondDesignator stm) {
		Code.putJump(doAddr);
		doAddresses.remove((Integer)doAddr);
		if(doAddresses.size()>0)
			doAddr=doAddresses.get(doAddresses.size()-1);
		
		for(Integer p:currPatchesNotCond)
			Code.fixup(p);
		
		for(Integer p:currBreakAddresses)
			Code.fixup(p);
		
		breakAddresses.remove(currBreakAddresses);
		if(breakAddresses.size()>0)
			currBreakAddresses=breakAddresses.get(breakAddresses.size()-1);
		
		patchesCond.remove(currPatchesCond);
		if(patchesCond.size()>0)
			currPatchesCond=patchesCond.get(patchesCond.size()-1);
		
		patchesNotCond.remove(currPatchesNotCond);
		if(patchesNotCond.size()>0)
			currPatchesNotCond=patchesNotCond.get(patchesNotCond.size()-1);
	}
	
	@Override
	public void visit(StatementBreak stm) {
		currBreakAddresses.add(Code.pc+1);
		Code.putJump(0);
	}
	
	@Override
	public void visit(StatementContinue stm) {
		currContAddresses.add(Code.pc+1);
		Code.putJump(0);
	}
	
	@Override
	public void visit(LparenDoWhile lp) {
		for(Integer ca:currContAddresses) {
			Code.fixup(ca);
		}
		contAddresses.remove(currContAddresses);
		if(contAddresses.size()>0)
			currContAddresses=contAddresses.get(contAddresses.size()-1); 
	}
	
	@Override
	public void visit(ExprMap map) {
		
		int sizeOfLdInstr=0;
		
		Obj func=map.getDesignator1().obj;
		if (func.getLevel()==0) { // global variable 
      	  	sizeOfLdInstr=3;
		}else {
			// local variable
			if (0 <= func.getAdr() && func.getAdr() <= 3) 
				sizeOfLdInstr=1;
			else
				sizeOfLdInstr=2; 
		}
		
		Code.loadConst(0);
		Code.put(Code.dup);
		Code.load(map.getDesignator1().obj);
		Code.loadConst(0);
		Code.put(Code.aload);
		Code.put(Code.call);
		Code.put2(map.getDesignator().obj.getAdr()-(Code.pc-1));
		Code.put(Code.add);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.put(Code.dup_x1);
		Code.load(map.getDesignator1().obj);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.dup);
		Code.load(map.getDesignator1().obj);
		Code.put(Code.arraylength);
		Code.putFalseJump(Code.ge,Code.pc-(14+2*sizeOfLdInstr));
		Code.put(Code.pop);
		Code.put(Code.pop);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.pop);
	}
	
	private void emptyTheSet(Obj o) {
		Code.load(o);
		Code.loadConst(0);
		Code.loadConst(0);
		Code.put(Code.astore);
	}
	
	@Override
	public void visit(DesignatorStatementAsSetop des) {
		
		if(des.getDesignator().obj!=des.getDesignator1().obj && des.getDesignator().obj!=des.getDesignator2().obj)
			emptyTheSet(des.getDesignator().obj);
		
		Code.load(des.getDesignator1().obj);
		Code.loadConst(1);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.dup);
		Code.loadConst(1);
		Code.put(Code.aload);
		Code.load(des.getDesignator().obj);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.call);
		Code.put2(Tab.find("add").getAdr()-(Code.pc-1));
		Code.put(Code.dup_x1);
		Code.put(Code.dup_x2);
		Code.put(Code.arraylength);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.put(Code.dup_x1);
		Code.putFalseJump(Code.gt,Code.pc+7);
		Code.put(Code.dup_x2);
		if(des.getDesignator().obj.getLevel()==0) {
			Code.putJump(Code.pc-21);	
		}else {
			if (0 <= des.getDesignator().obj.getAdr() && des.getDesignator().obj.getAdr() <= 3) {
				Code.putJump(Code.pc-19);
			}else {
				Code.putJump(Code.pc-20);
			}
		}
		Code.put(Code.pop);
		Code.put(Code.pop);
		Code.put(Code.pop);
		
		Code.load(des.getDesignator2().obj);
		Code.loadConst(1);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.dup);
		Code.loadConst(1);
		Code.put(Code.aload);
		Code.load(des.getDesignator().obj);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.call);
		Code.put2(Tab.find("add").getAdr()-(Code.pc-1));
		Code.put(Code.dup_x1);
		Code.put(Code.dup_x2);
		Code.put(Code.arraylength);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.put(Code.dup_x1);
		Code.putFalseJump(Code.gt,Code.pc+7);
		Code.put(Code.dup_x2);
		if(des.getDesignator().obj.getLevel()==0) {
			Code.putJump(Code.pc-21);	
		}else {
			if (0 <= des.getDesignator().obj.getAdr() && des.getDesignator().obj.getAdr() <= 3) {
				Code.putJump(Code.pc-19);
			}else {
				Code.putJump(Code.pc-20);
			}
		}
		Code.put(Code.pop);
		Code.put(Code.pop);
		Code.put(Code.pop);
		
	}
	
	@Override
	public void visit(MultipleFactors mf) {
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.dup);
		Code.put(Code.dup);
		Code.put(Code.mul);
		Code.put(Code.dup_x2);
		Code.put(Code.pop);
		Code.put(Code.dup_x1);
		Code.put(Code.pop);
		Code.put(Code.dup);
		Code.put(Code.dup);
		Code.put(Code.mul);
		Code.put(Code.dup_x2);
		Code.put(Code.pop);
		Code.loadConst(2);
		Code.put(Code.mul);
		Code.put(Code.mul);
		Code.put(Code.add);
		Code.put(Code.add);
	}
	
}
