// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class MultipleFactors extends Factor {

    private Factor Factor;
    private FactorAt FactorAt;

    public MultipleFactors (Factor Factor, FactorAt FactorAt) {
        this.Factor=Factor;
        if(Factor!=null) Factor.setParent(this);
        this.FactorAt=FactorAt;
        if(FactorAt!=null) FactorAt.setParent(this);
    }

    public Factor getFactor() {
        return Factor;
    }

    public void setFactor(Factor Factor) {
        this.Factor=Factor;
    }

    public FactorAt getFactorAt() {
        return FactorAt;
    }

    public void setFactorAt(FactorAt FactorAt) {
        this.FactorAt=FactorAt;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Factor!=null) Factor.accept(visitor);
        if(FactorAt!=null) FactorAt.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Factor!=null) Factor.traverseTopDown(visitor);
        if(FactorAt!=null) FactorAt.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Factor!=null) Factor.traverseBottomUp(visitor);
        if(FactorAt!=null) FactorAt.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MultipleFactors(\n");

        if(Factor!=null)
            buffer.append(Factor.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FactorAt!=null)
            buffer.append(FactorAt.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MultipleFactors]");
        return buffer.toString();
    }
}
