// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class ListOfStatementsOptional extends StatementOptional {

    private StatementOptional StatementOptional;
    private Statement Statement;

    public ListOfStatementsOptional (StatementOptional StatementOptional, Statement Statement) {
        this.StatementOptional=StatementOptional;
        if(StatementOptional!=null) StatementOptional.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public StatementOptional getStatementOptional() {
        return StatementOptional;
    }

    public void setStatementOptional(StatementOptional StatementOptional) {
        this.StatementOptional=StatementOptional;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(StatementOptional!=null) StatementOptional.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(StatementOptional!=null) StatementOptional.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(StatementOptional!=null) StatementOptional.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ListOfStatementsOptional(\n");

        if(StatementOptional!=null)
            buffer.append(StatementOptional.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ListOfStatementsOptional]");
        return buffer.toString();
    }
}
