// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class FactorSubMinus extends FactorAt {

    private FactorS FactorS;

    public FactorSubMinus (FactorS FactorS) {
        this.FactorS=FactorS;
        if(FactorS!=null) FactorS.setParent(this);
    }

    public FactorS getFactorS() {
        return FactorS;
    }

    public void setFactorS(FactorS FactorS) {
        this.FactorS=FactorS;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(FactorS!=null) FactorS.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FactorS!=null) FactorS.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FactorS!=null) FactorS.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FactorSubMinus(\n");

        if(FactorS!=null)
            buffer.append(FactorS.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FactorSubMinus]");
        return buffer.toString();
    }
}
