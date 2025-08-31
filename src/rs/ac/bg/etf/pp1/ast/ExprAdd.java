// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class ExprAdd extends Expr {

    private AddopOptional AddopOptional;

    public ExprAdd (AddopOptional AddopOptional) {
        this.AddopOptional=AddopOptional;
        if(AddopOptional!=null) AddopOptional.setParent(this);
    }

    public AddopOptional getAddopOptional() {
        return AddopOptional;
    }

    public void setAddopOptional(AddopOptional AddopOptional) {
        this.AddopOptional=AddopOptional;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(AddopOptional!=null) AddopOptional.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(AddopOptional!=null) AddopOptional.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(AddopOptional!=null) AddopOptional.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ExprAdd(\n");

        if(AddopOptional!=null)
            buffer.append(AddopOptional.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ExprAdd]");
        return buffer.toString();
    }
}
