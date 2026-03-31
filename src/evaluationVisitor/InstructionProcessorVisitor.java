package evaluationVisitor;

import model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class InstructionProcessorVisitor implements ArrayOperationsEvaluationVisitor<Object> {

    private HashMap<String, Variable<?>> symbolTable;
    private List<String> semanticErrors;

    public InstructionProcessorVisitor(HashMap<String, Variable<?>> symbolTable, List<String> semanticErrors) {
        this.symbolTable = symbolTable;
        this.semanticErrors = semanticErrors;
    }

    @Override
    public Object visit(Program program) {
        if (!semanticErrors.isEmpty()) {
            System.err.println("Semantic errors detected:");
            for (String error : semanticErrors) {
                System.err.println("  " + error);
            }
            return null;
        }
        for (Instruction<?> instruction : program.instructions) {
            instruction.accept(this);
        }
        return null;
    }

    @Override
    public Integer visit(Max max) {
        return Collections.max(max.getData());
    }

    @Override
    public Integer visit(Min min) {
        return Collections.min(min.getData());
    }

    @Override
    public Integer visit(SecondMin secondMin) {
        ArrayList<Integer> data = new ArrayList<>(secondMin.getData());
        Collections.sort(data);
        return data.get(1);
    }

    @Override
    public Integer visit(SecondMax secondMax) {
        ArrayList<Integer> data = new ArrayList<>(secondMax.getData());
        Collections.sort(data);
        return data.get(data.size() - 2);
    }

    @Override
    public Integer visit(Median median) {
        ArrayList<Integer> data = new ArrayList<>(median.getData());
        Collections.sort(data);
        int mid = data.size() / 2;
        if (data.size() % 2 != 0) {
            return data.get(mid);
        } else {
            return (data.get(mid - 1) + data.get(mid)) / 2;
        }
    }


    @Override
    public Integer visit(Prod prod) {
        Integer res = 1;
        for (Integer e : prod.getData()) {
            res *= e;
        }
        return res;
    }

    @Override
    public ArrayList<Integer> visit(Sort sort) {
        ArrayList<Integer> res = new ArrayList<Integer>(sort.getData());
        Collections.sort(res);
        return res;
    }

    @Override
    public Integer visit(Sum sum) {
        Integer res = 0;
        for (Integer e : sum.getData()) {
            res += e;
        }
        return res;
    }

    @Override
    public ArrayList<Integer> visit(Intersection intersection) {
        return intersection.getResult();
    }

    @Override
    public ArrayList<Integer> visit(Union union) {
        return union.getResult();
    }

    @Override
    public ArrayList<Integer> visit(Difference difference) {
        return difference.getResult();
    }


    @Override
    public Object visit(VariableDeclaration<?> varDecl) {
        // Declaration is already handled during parsing (symbolTable populated by
        // AntlrToVarDecl).
        // Nothing to execute at runtime.
        return null;
    }

    @Override
    public Object visit(Affectation<?> affectation) {
        // Assignment side-effects (updating symbolTable) are already done
        // in AntlrToAffectation during model construction.
        return null;
    }

    @Override
    public Object visit(VarOut<?> varOut) {
        String id = varOut.getID();
        Variable<?> var = symbolTable.get(id);
        if (var == null) {
            System.err.println("Runtime error: variable " + id + " not found.");
        } else {
            System.out.println(var.getValue());
        }
        return null;
    }
}
