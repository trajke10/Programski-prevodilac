// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class StatementCondBranching extends Statement {

    private ConditionalBranching ConditionalBranching;

    public StatementCondBranching (ConditionalBranching ConditionalBranching) {
        this.ConditionalBranching=ConditionalBranching;
        if(ConditionalBranching!=null) ConditionalBranching.setParent(this);
    }

    public ConditionalBranching getConditionalBranching() {
        return ConditionalBranching;
    }

    public void setConditionalBranching(ConditionalBranching ConditionalBranching) {
        this.ConditionalBranching=ConditionalBranching;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConditionalBranching!=null) ConditionalBranching.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConditionalBranching!=null) ConditionalBranching.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConditionalBranching!=null) ConditionalBranching.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementCondBranching(\n");

        if(ConditionalBranching!=null)
            buffer.append(ConditionalBranching.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [StatementCondBranching]");
        return buffer.toString();
    }
}
