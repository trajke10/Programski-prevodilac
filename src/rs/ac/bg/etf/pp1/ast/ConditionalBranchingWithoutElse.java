// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class ConditionalBranchingWithoutElse extends ConditionalBranching {

    private If If;
    private ConditionRp ConditionRp;
    private Statement Statement;

    public ConditionalBranchingWithoutElse (If If, ConditionRp ConditionRp, Statement Statement) {
        this.If=If;
        if(If!=null) If.setParent(this);
        this.ConditionRp=ConditionRp;
        if(ConditionRp!=null) ConditionRp.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public If getIf() {
        return If;
    }

    public void setIf(If If) {
        this.If=If;
    }

    public ConditionRp getConditionRp() {
        return ConditionRp;
    }

    public void setConditionRp(ConditionRp ConditionRp) {
        this.ConditionRp=ConditionRp;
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
        if(If!=null) If.accept(visitor);
        if(ConditionRp!=null) ConditionRp.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(If!=null) If.traverseTopDown(visitor);
        if(ConditionRp!=null) ConditionRp.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(If!=null) If.traverseBottomUp(visitor);
        if(ConditionRp!=null) ConditionRp.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConditionalBranchingWithoutElse(\n");

        if(If!=null)
            buffer.append(If.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConditionRp!=null)
            buffer.append(ConditionRp.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConditionalBranchingWithoutElse]");
        return buffer.toString();
    }
}
