package ParseTreeVisitor;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluationVisitor.Variable;
import model.Affectation;
import model.ComplexOp;
import model.SimpleOp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToAffectation extends ArrayOperationsBaseVisitor<Affectation> {
    private List<String> semanticErrors;
    private HashMap<String, Variable<?>> symbolTable;

    public AntlrToAffectation(List<String> semanticErrors, HashMap<String, Variable<?>> symbolTable) {
        this.semanticErrors = semanticErrors;
        this.symbolTable = symbolTable;
    }

    @Override
    public Affectation visitAffectsimpleop(ArrayOperationsParser.AffectsimpleopContext ctx) {
        String id = ctx.ID().getText();

        AntlrToSimpleOp simpleOpVisitor = new AntlrToSimpleOp(semanticErrors, symbolTable);
        SimpleOp<?> value = simpleOpVisitor.visit(ctx.simpleop());

        Affectation<SimpleOp<?>> affectation = new Affectation<>(id, value);

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable " + id + " not declared.");
        } else {
            Variable var = symbolTable.get(id);
            String actualType = (value instanceof model.Sort) ? "array" : "int";
            if (!var.getType().equals(actualType)) {
                semanticErrors.add("Error: type mismatch for variable " + id + " (expected " + var.getType()
                        + " but got " + actualType + ")");
            } else {
                if (value instanceof model.Sort) {
                    ((Variable<ArrayList<Integer>>) var).setValue(((model.Sort) value).getResult());
                } else if (value instanceof model.Sum) {
                    ((Variable<Integer>) var).setValue(((model.Sum) value).getResult());
                } else if (value instanceof model.Prod) {
                    ((Variable<Integer>) var).setValue(((model.Prod) value).getResult());
                } else if (value instanceof model.Max) {
                    ((Variable<Integer>) var).setValue(((model.Max) value).getResult());
                } else if (value instanceof model.Min) {
                    ((Variable<Integer>) var).setValue(((model.Min) value).getResult());
                } else if (value instanceof model.SecondMin) {
                    ((Variable<Integer>) var).setValue(((model.SecondMin) value).getResult());
                } else if (value instanceof model.SecondMax) {
                    ((Variable<Integer>) var).setValue(((model.SecondMax) value).getResult());
                } else if (value instanceof model.Median) {
                    ((Variable<Integer>) var).setValue(((model.Median) value).getResult());
                }

            }
        }
        return affectation;
    }

    @Override
    public Affectation<?> visitAffectcomplexop(ArrayOperationsParser.AffectcomplexopContext ctx) {
        String id = ctx.ID().getText();

        AntlrToComplexOp complexOpVisitor = new AntlrToComplexOp(semanticErrors, symbolTable);
        ComplexOp<?> value = complexOpVisitor.visit(ctx.complexop());

        Affectation<ComplexOp<?>> affectation = new Affectation<>(id, value);

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable " + id + " not declared.");
        } else {
            Variable<?> var = symbolTable.get(id);
            String actualType = "array"; // All complex ops (intersection, union, difference) return an array
            if (!var.getType().equals(actualType)) {
                semanticErrors.add("Error: type mismatch for variable " + id + " (expected " + var.getType()
                        + " but got " + actualType + ")");
            } else {
                if (value instanceof model.Intersection) {
                    ((Variable<ArrayList<Integer>>) var).setValue(((model.Intersection) value).getResult());
                } else if (value instanceof model.Union) {
                    ((Variable<ArrayList<Integer>>) var).setValue(((model.Union) value).getResult());
                } else if (value instanceof model.Difference) {
                    ((Variable<ArrayList<Integer>>) var).setValue(((model.Difference) value).getResult());
                }
            }
        }
        return affectation;
    }

    @Override
    public Affectation<?> visitAffectarray(ArrayOperationsParser.AffectarrayContext ctx) {
        String id = ctx.ID().getText();

        AntlrToArray arrayVisitor = new AntlrToArray();
        ArrayList<Integer> value = arrayVisitor.visit(ctx.array());

        Affectation<ArrayList<Integer>> affectation = new Affectation<>(id, value);

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable " + id + " not declared.");
        } else {
            Variable<?> var = symbolTable.get(id);
            if (!var.getType().equals("array")) {
                semanticErrors.add(
                        "Error: type mismatch for variable " + id + " (expected " + var.getType() + " but got array)");
            } else {
                ((Variable<ArrayList<Integer>>) var).setValue(value);
            }
        }
        return affectation;
    }

    @Override
    public Affectation<?> visitAffectint(ArrayOperationsParser.AffectintContext ctx) {
        String id = ctx.ID().getText();

        Integer value = Integer.parseInt(ctx.INT().getText());

        Affectation<Integer> affectation = new Affectation<>(id, value);

        if (!symbolTable.containsKey(id)) {
            semanticErrors.add("Error: variable " + id + " not declared.");
        } else {
            Variable<?> var = symbolTable.get(id);
            if (!var.getType().equals("int")) {
                semanticErrors.add(
                        "Error: type mismatch for variable " + id + " (expected " + var.getType() + " but got int)");
            } else {
                ((Variable<Integer>) var).setValue(value);
            }
        }
        return affectation;
    }
}
