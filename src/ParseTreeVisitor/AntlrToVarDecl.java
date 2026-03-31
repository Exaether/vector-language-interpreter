package ParseTreeVisitor;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluationVisitor.Variable;
import model.VariableDeclaration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToVarDecl extends ArrayOperationsBaseVisitor<VariableDeclaration> {
    private List<String> semanticErrors;
    private HashMap<String, Variable<?>> symbolTable;

    public AntlrToVarDecl(List<String> semanticErrors, HashMap<String, Variable<?>> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
    }

    @Override
    public VariableDeclaration visitVararray(ArrayOperationsParser.VararrayContext ctx) {
        String type = ctx.getChild(0).getText();
        String id = ctx.getChild(1).getText();
        symbolTable.put(id, new Variable<ArrayList<Integer>>(id, type));
        return new VariableDeclaration<ArrayList<Integer>>(type, id);
    }

    @Override
    public VariableDeclaration visitVarint(ArrayOperationsParser.VarintContext ctx) {
        String type = ctx.getChild(0).getText();
        String id = ctx.getChild(1).getText();
        symbolTable.put(id, new Variable<Integer>(id, type));
        return new VariableDeclaration<Integer>(type, id);
    }

    @Override
    public VariableDeclaration visitInitvararray(ArrayOperationsParser.InitvararrayContext ctx) {
        AntlrToArray arrayVisitor = new AntlrToArray();
        String type = ctx.getChild(0).getText();
        String id = ctx.getChild(1).getText();
        ArrayList<Integer> value = arrayVisitor.visit(ctx.getChild(3));
        symbolTable.put(id, new Variable<ArrayList<Integer>>(id, type, value));
        return new VariableDeclaration<ArrayList<Integer>>(type, id, value);
    }

    @Override
    public VariableDeclaration visitInitvarint(ArrayOperationsParser.InitvarintContext ctx) {
        String type = ctx.getChild(0).getText();
        String id = ctx.getChild(1).getText();
        Integer value = Integer.parseInt(ctx.getChild(3).getText());
        symbolTable.put(id, new Variable<Integer>(id, type, value));
        return new VariableDeclaration<Integer>(type, id, value);
    }
}
