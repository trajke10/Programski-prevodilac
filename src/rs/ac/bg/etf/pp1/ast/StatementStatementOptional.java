// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class StatementStatementOptional extends Statement {

    private StatementOptional StatementOptional;

    public StatementStatementOptional (StatementOptional StatementOptional) {
        this.StatementOptional=StatementOptional;
        if(StatementOptional!=null) StatementOptional.setParent(this);
    }

    public StatementOptional getStatementOptional() {
        return StatementOptional;
    }

    public void setStatementOptional(StatementOptional StatementOptional) {
        this.StatementOptional=StatementOptional;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(StatementOptional!=null) StatementOptional.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(StatementOptional!=null) StatementOptional.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(StatementOptional!=null) StatementOptional.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementStatementOptional(\n");

        if(StatementOptional!=null)
            buffer.append(StatementOptional.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [StatementStatementOptional]");
        return buffer.toString();
    }
}
