// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class ListOfVarsInMethod extends VarDeclMethod {

    private VarDeclMethod VarDeclMethod;
    private VarDecl VarDecl;

    public ListOfVarsInMethod (VarDeclMethod VarDeclMethod, VarDecl VarDecl) {
        this.VarDeclMethod=VarDeclMethod;
        if(VarDeclMethod!=null) VarDeclMethod.setParent(this);
        this.VarDecl=VarDecl;
        if(VarDecl!=null) VarDecl.setParent(this);
    }

    public VarDeclMethod getVarDeclMethod() {
        return VarDeclMethod;
    }

    public void setVarDeclMethod(VarDeclMethod VarDeclMethod) {
        this.VarDeclMethod=VarDeclMethod;
    }

    public VarDecl getVarDecl() {
        return VarDecl;
    }

    public void setVarDecl(VarDecl VarDecl) {
        this.VarDecl=VarDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(VarDeclMethod!=null) VarDeclMethod.accept(visitor);
        if(VarDecl!=null) VarDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(VarDeclMethod!=null) VarDeclMethod.traverseTopDown(visitor);
        if(VarDecl!=null) VarDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(VarDeclMethod!=null) VarDeclMethod.traverseBottomUp(visitor);
        if(VarDecl!=null) VarDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ListOfVarsInMethod(\n");

        if(VarDeclMethod!=null)
            buffer.append(VarDeclMethod.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDecl!=null)
            buffer.append(VarDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ListOfVarsInMethod]");
        return buffer.toString();
    }
}
