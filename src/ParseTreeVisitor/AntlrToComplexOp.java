package ParseTreeVisitor;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluationVisitor.Variable;
import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToComplexOp extends ArrayOperationsBaseVisitor<ComplexOp<?>> {
    private List<String> semanticErrors;
    private HashMap<String, Variable<?>> symbolTable;
    private AntlrToOperand operandVisitor;

    AntlrToComplexOp(List<String> semanticErrors, HashMap<String, Variable<?>> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
        this.operandVisitor = new AntlrToOperand(semanticErrors, symbolTable);
    }

    @Override
    public ComplexOp<?> visitIntersection(ArrayOperationsParser.IntersectionContext ctx) {
        Intersection op = new Intersection();
        op.setOp1(ctx.operand(0).accept(operandVisitor));
        op.setOp2(ctx.operand(1).accept(operandVisitor));
        return op;
    }

    @Override
    public ComplexOp<?> visitUnion(ArrayOperationsParser.UnionContext ctx) {
        Union op = new Union();
        op.setOp1(ctx.operand(0).accept(operandVisitor));
        op.setOp2(ctx.operand(1).accept(operandVisitor));
        return op;
    }

    @Override
    public ComplexOp<?> visitDifference(ArrayOperationsParser.DifferenceContext ctx) {
        Difference op = new Difference();
        op.setOp1(ctx.operand(0).accept(operandVisitor));
        op.setOp2(ctx.operand(1).accept(operandVisitor));
        return op;
    }
}
