// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class StatementDoWhile extends Statement {

    private Do Do;
    private Statement Statement;
    private LparenDoWhile LparenDoWhile;

    public StatementDoWhile (Do Do, Statement Statement, LparenDoWhile LparenDoWhile) {
        this.Do=Do;
        if(Do!=null) Do.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
        this.LparenDoWhile=LparenDoWhile;
        if(LparenDoWhile!=null) LparenDoWhile.setParent(this);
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

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Do!=null) Do.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
        if(LparenDoWhile!=null) LparenDoWhile.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Do!=null) Do.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
        if(LparenDoWhile!=null) LparenDoWhile.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Do!=null) Do.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        if(LparenDoWhile!=null) LparenDoWhile.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementDoWhile(\n");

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

        buffer.append(tab);
        buffer.append(") [StatementDoWhile]");
        return buffer.toString();
    }
}
