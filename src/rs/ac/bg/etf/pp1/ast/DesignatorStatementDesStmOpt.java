// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class DesignatorStatementDesStmOpt extends DesignatorStatement {

    private Designator Designator;
    private DesignatorStmOption DesignatorStmOption;

    public DesignatorStatementDesStmOpt (Designator Designator, DesignatorStmOption DesignatorStmOption) {
        this.Designator=Designator;
        if(Designator!=null) Designator.setParent(this);
        this.DesignatorStmOption=DesignatorStmOption;
        if(DesignatorStmOption!=null) DesignatorStmOption.setParent(this);
    }

    public Designator getDesignator() {
        return Designator;
    }

    public void setDesignator(Designator Designator) {
        this.Designator=Designator;
    }

    public DesignatorStmOption getDesignatorStmOption() {
        return DesignatorStmOption;
    }

    public void setDesignatorStmOption(DesignatorStmOption DesignatorStmOption) {
        this.DesignatorStmOption=DesignatorStmOption;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Designator!=null) Designator.accept(visitor);
        if(DesignatorStmOption!=null) DesignatorStmOption.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Designator!=null) Designator.traverseTopDown(visitor);
        if(DesignatorStmOption!=null) DesignatorStmOption.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Designator!=null) Designator.traverseBottomUp(visitor);
        if(DesignatorStmOption!=null) DesignatorStmOption.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorStatementDesStmOpt(\n");

        if(Designator!=null)
            buffer.append(Designator.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorStmOption!=null)
            buffer.append(DesignatorStmOption.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesignatorStatementDesStmOpt]");
        return buffer.toString();
    }
}
