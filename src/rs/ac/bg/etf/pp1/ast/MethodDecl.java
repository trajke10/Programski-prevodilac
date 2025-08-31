// generated with ast extension for cup
// version 0.8
// 19/7/2025 13:52:29


package rs.ac.bg.etf.pp1.ast;

public class MethodDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private MethodSignature MethodSignature;
    private VarDeclMethod VarDeclMethod;
    private StatementMethod StatementMethod;

    public MethodDecl (MethodSignature MethodSignature, VarDeclMethod VarDeclMethod, StatementMethod StatementMethod) {
        this.MethodSignature=MethodSignature;
        if(MethodSignature!=null) MethodSignature.setParent(this);
        this.VarDeclMethod=VarDeclMethod;
        if(VarDeclMethod!=null) VarDeclMethod.setParent(this);
        this.StatementMethod=StatementMethod;
        if(StatementMethod!=null) StatementMethod.setParent(this);
    }

    public MethodSignature getMethodSignature() {
        return MethodSignature;
    }

    public void setMethodSignature(MethodSignature MethodSignature) {
        this.MethodSignature=MethodSignature;
    }

    public VarDeclMethod getVarDeclMethod() {
        return VarDeclMethod;
    }

    public void setVarDeclMethod(VarDeclMethod VarDeclMethod) {
        this.VarDeclMethod=VarDeclMethod;
    }

    public StatementMethod getStatementMethod() {
        return StatementMethod;
    }

    public void setStatementMethod(StatementMethod StatementMethod) {
        this.StatementMethod=StatementMethod;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(MethodSignature!=null) MethodSignature.accept(visitor);
        if(VarDeclMethod!=null) VarDeclMethod.accept(visitor);
        if(StatementMethod!=null) StatementMethod.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(MethodSignature!=null) MethodSignature.traverseTopDown(visitor);
        if(VarDeclMethod!=null) VarDeclMethod.traverseTopDown(visitor);
        if(StatementMethod!=null) StatementMethod.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(MethodSignature!=null) MethodSignature.traverseBottomUp(visitor);
        if(VarDeclMethod!=null) VarDeclMethod.traverseBottomUp(visitor);
        if(StatementMethod!=null) StatementMethod.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MethodDecl(\n");

        if(MethodSignature!=null)
            buffer.append(MethodSignature.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclMethod!=null)
            buffer.append(VarDeclMethod.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementMethod!=null)
            buffer.append(StatementMethod.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MethodDecl]");
        return buffer.toString();
    }
}
