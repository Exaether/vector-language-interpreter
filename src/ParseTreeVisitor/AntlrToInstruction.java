package ParseTreeVisitor;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluationVisitor.Variable;
import model.Instruction;

import java.util.HashMap;
import java.util.List;

public class AntlrToInstruction extends ArrayOperationsBaseVisitor<Instruction<Object>> {

    private List<String> semanticErrors;
    private HashMap<String, Variable<?>> symbolTable;

    public AntlrToInstruction(List<String> semanticErrors, HashMap<String, Variable<?>> symbolTable) {
        this.symbolTable = symbolTable;
        this.semanticErrors = semanticErrors;
    }

    @Override
    public Instruction<Object> visitSimpleopinstruction(ArrayOperationsParser.SimpleopinstructionContext ctx) {
        // helper visitor
        AntlrToSimpleOp simpleOpVisitor = new AntlrToSimpleOp(semanticErrors, symbolTable);

        return (Instruction<Object>) simpleOpVisitor.visit(ctx.simpleop());
    }

    @Override
    public Instruction<Object> visitComplexopinstruction(ArrayOperationsParser.ComplexopinstructionContext ctx) {
        AntlrToComplexOp complexOpVisitor = new AntlrToComplexOp(semanticErrors, symbolTable);
        return (Instruction<Object>) complexOpVisitor.visit(ctx.complexop());
    }

    @Override
    public Instruction<Object> visitVardeclinstruction(ArrayOperationsParser.VardeclinstructionContext ctx) {
        AntlrToVarDecl varDeclVisitor = new AntlrToVarDecl(semanticErrors, symbolTable);
        return varDeclVisitor.visit(ctx.vardecl());
    }

    @Override
    public Instruction<Object> visitVaroutinstruction(ArrayOperationsParser.VaroutinstructionContext ctx) {
        AntlrToVarOut varOutVisitor = new AntlrToVarOut(semanticErrors, symbolTable);
        return varOutVisitor.visit(ctx.varout());
    }

    @Override
    public Instruction<Object> visitAffectationinstruction(ArrayOperationsParser.AffectationinstructionContext ctx) {
        AntlrToAffectation affectationVisitor = new AntlrToAffectation(semanticErrors, symbolTable);
        return affectationVisitor.visit(ctx.affectation());
    }


}
