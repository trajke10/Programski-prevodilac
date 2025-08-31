// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class StatementDoWhileCondDesignator extends Statement {

    private Do Do;
    private Statement Statement;
    private LparenDoWhile LparenDoWhile;
    private Condition Condition;
    private DoWhileComma DoWhileComma;
    private DesignatorStatement DesignatorStatement;

    public StatementDoWhileCondDesignator (Do Do, Statement Statement, LparenDoWhile LparenDoWhile, Condition Condition, DoWhileComma DoWhileComma, DesignatorStatement DesignatorStatement) {
        this.Do=Do;
        if(Do!=null) Do.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
        this.LparenDoWhile=LparenDoWhile;
        if(LparenDoWhile!=null) LparenDoWhile.setParent(this);
        this.Condition=Condition;
        if(Condition!=null) Condition.setParent(this);
        this.DoWhileComma=DoWhileComma;
        if(DoWhileComma!=null) DoWhileComma.setParent(this);
        this.DesignatorStatement=DesignatorStatement;
        if(DesignatorStatement!=null) DesignatorStatement.setParent(this);
    }

    public Do getDo() {
        return Do;
    }

    public void setDo(Do Do) {
        this.Do=Do;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public LparenDoWhile getLparenDoWhile() {
        return LparenDoWhile;
    }

    public void setLparenDoWhile(LparenDoWhile LparenDoWhile) {
        this.LparenDoWhile=LparenDoWhile;
    }

    public Condition getCondition() {
        return Condition;
    }

    public void setCondition(Condition Condition) {
        this.Condition=Condition;
    }

    public DoWhileComma getDoWhileComma() {
        return DoWhileComma;
    }

    public void setDoWhileComma(DoWhileComma DoWhileComma) {
        this.DoWhileComma=DoWhileComma;
    }

    public DesignatorStatement getDesignatorStatement() {
        return DesignatorStatement;
    }

    public void setDesignatorStatement(DesignatorStatement DesignatorStatement) {
        this.DesignatorStatement=DesignatorStatement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Do!=null) Do.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
        if(LparenDoWhile!=null) LparenDoWhile.accept(visitor);
        if(Condition!=null) Condition.accept(visitor);
        if(DoWhileComma!=null) DoWhileComma.accept(visitor);
        if(DesignatorStatement!=null) DesignatorStatement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Do!=null) Do.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
        if(LparenDoWhile!=null) LparenDoWhile.traverseTopDown(visitor);
        if(Condition!=null) Condition.traverseTopDown(visitor);
        if(DoWhileComma!=null) DoWhileComma.traverseTopDown(visitor);
        if(DesignatorStatement!=null) DesignatorStatement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Do!=null) Do.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        if(LparenDoWhile!=null) LparenDoWhile.traverseBottomUp(visitor);
        if(Condition!=null) Condition.traverseBottomUp(visitor);
        if(DoWhileComma!=null) DoWhileComma.traverseBottomUp(visitor);
        if(DesignatorStatement!=null) DesignatorStatement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementDoWhileCondDesignator(\n");

        if(Do!=null)
            buffer.append(Do.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(LparenDoWhile!=null)
            buffer.append(LparenDoWhile.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Condition!=null)
            buffer.append(Condition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DoWhileComma!=null)
            buffer.append(DoWhileComma.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorStatement!=null)
            buffer.append(DesignatorStatement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [StatementDoWhileCondDesignator]");
        return buffer.toString();
    }
}
