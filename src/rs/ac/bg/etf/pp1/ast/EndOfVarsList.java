// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class EndOfVarsList extends VarDeclList {

    private LastVariable LastVariable;

    public EndOfVarsList (LastVariable LastVariable) {
        this.LastVariable=LastVariable;
        if(LastVariable!=null) LastVariable.setParent(this);
    }

    public LastVariable getLastVariable() {
        return LastVariable;
    }

    public void setLastVariable(LastVariable LastVariable) {
        this.LastVariable=LastVariable;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(LastVariable!=null) LastVariable.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(LastVariable!=null) LastVariable.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(LastVariable!=null) LastVariable.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EndOfVarsList(\n");

        if(LastVariable!=null)
            buffer.append(LastVariable.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EndOfVarsList]");
        return buffer.toString();
    }
}
