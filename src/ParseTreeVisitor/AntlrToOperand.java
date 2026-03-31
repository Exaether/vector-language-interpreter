package ParseTreeVisitor;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluationVisitor.Variable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToOperand extends ArrayOperationsBaseVisitor<ArrayList<Integer>> {
    private AntlrToArray arrayVisitor;
    private List<String> semanticErrors;
    private HashMap<String, Variable<?>> symbolTable;

    public AntlrToOperand(List<String> semanticErrors, HashMap<String, Variable<?>> symbolTable) {
        this.arrayVisitor = new AntlrToArray();
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
    }

    @Override
    public ArrayList<Integer> visitArrayoperand(ArrayOperationsParser.ArrayoperandContext ctx) {
        return arrayVisitor.visit(ctx.array());
    }

    @Override
    public ArrayList<Integer> visitIdoperand(ArrayOperationsParser.IdoperandContext ctx) {
        String id = ctx.ID().getText();
        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: operand " + id + " not declared.");
        } else {
            Variable<?> var = symbolTable.get(id);
            if (symbolTable.get(id).getValue() == null) {
                semanticErrors.add("Error: variable " + id + " not initialized.");
            } else if (!var.getType().equals("array")) {
                semanticErrors.add("Error: operand " + id + " is not an array.");
            } else {
                return (ArrayList<Integer>) var.getValue();
            }
        }
        return new ArrayList<Integer>();
    }
}
