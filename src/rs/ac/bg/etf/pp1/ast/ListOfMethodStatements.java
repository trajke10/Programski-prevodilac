// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class ListOfMethodStatements extends StatementMethod {

    private StatementMethod StatementMethod;
    private Statement Statement;

    public ListOfMethodStatements (StatementMethod StatementMethod, Statement Statement) {
        this.StatementMethod=StatementMethod;
        if(StatementMethod!=null) StatementMethod.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public StatementMethod getStatementMethod() {
        return StatementMethod;
    }

    public void setStatementMethod(StatementMethod StatementMethod) {
        this.StatementMethod=StatementMethod;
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
        if(StatementMethod!=null) StatementMethod.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(StatementMethod!=null) StatementMethod.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(StatementMethod!=null) StatementMethod.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ListOfMethodStatements(\n");

        if(StatementMethod!=null)
            buffer.append(StatementMethod.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ListOfMethodStatements]");
        return buffer.toString();
    }
}
