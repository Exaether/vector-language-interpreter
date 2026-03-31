package ParseTreeVisitor;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluationVisitor.Variable;
import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToSimpleOp extends ArrayOperationsBaseVisitor<SimpleOp<?>> {
    private List<String> semanticErrors;
    private HashMap<String, Variable<?>> symbolTable;
    private AntlrToOperand operandVisitor;

    AntlrToSimpleOp(List<String> semanticErrors, HashMap<String, Variable<?>> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
        this.operandVisitor = new AntlrToOperand(semanticErrors, symbolTable);
    }

    @Override
    public SimpleOp<?> visitMin(ArrayOperationsParser.MinContext ctx) {
        Min op = new Min();
        op.setData((ArrayList<Integer>) operandVisitor.visit(ctx.operand()));
        return op;
    }

    @Override
    public SimpleOp<?> visitSecondMin(ArrayOperationsParser.SecondMinContext ctx) {
        SecondMin op = new SecondMin();
        op.setData((ArrayList<Integer>) operandVisitor.visit(ctx.operand()));
        return op;
    }

    @Override
    public SimpleOp<?> visitSecondMax(ArrayOperationsParser.SecondMaxContext ctx) {
        SecondMax op = new SecondMax();
        op.setData((ArrayList<Integer>) operandVisitor.visit(ctx.operand()));
        return op;
    }

    @Override
    public SimpleOp<?> visitMedian(ArrayOperationsParser.MedianContext ctx) {
        Median op = new Median();
        op.setData((ArrayList<Integer>) operandVisitor.visit(ctx.operand()));
        return op;
    }


    @Override
    public SimpleOp<?> visitMax(ArrayOperationsParser.MaxContext ctx) {
        Max op = new Max();
        op.setData((ArrayList<Integer>) operandVisitor.visit(ctx.operand()));
        return op;
    }

    @Override
    public SimpleOp<?> visitProd(ArrayOperationsParser.ProdContext ctx) {
        Prod op = new Prod();
        op.setData((ArrayList<Integer>) operandVisitor.visit(ctx.operand()));
        return op;
    }

    @Override
    public SimpleOp<?> visitSort(ArrayOperationsParser.SortContext ctx) {
        Sort op = new Sort();
        op.setData((ArrayList<Integer>) operandVisitor.visit(ctx.operand()));
        return op;
    }

    @Override
    public SimpleOp<?> visitSum(ArrayOperationsParser.SumContext ctx) {
        Sum op = new Sum();
        op.setData((ArrayList<Integer>) operandVisitor.visit(ctx.operand()));
        return op;
    }
}
