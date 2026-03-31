package ParseTreeVisitor;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluationVisitor.Variable;
import model.VarOut;

import java.util.HashMap;
import java.util.List;

public class AntlrToVarOut extends ArrayOperationsBaseVisitor<VarOut> {
    private List<String> semanticErrors;
    private HashMap<String, Variable<?>> symbolTable;

    public AntlrToVarOut(List<String> semanticErrors, HashMap<String, Variable<?>> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
    }

    @Override
    public VarOut visitVarout(ArrayOperationsParser.VaroutContext ctx) {
        String id = ctx.ID().getText();

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable " + id + " not declared.");
        } else if (symbolTable.get(id).getValue() == null) {
            semanticErrors.add("Error: variable " + id + " not initialized.");
        }

        return new VarOut<>(id);
    }
}
