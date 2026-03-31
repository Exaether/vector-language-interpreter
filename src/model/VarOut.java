package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

public class VarOut<T> extends Instruction<T>{

    private String id;

    public VarOut(String id) {
        super();
        this.id = id;
    }

    public String getID() {
        return this.id;
    }

    @Override
    public Object accept(ArrayOperationsEvaluationVisitor<?> visitor) { return visitor.visit(this); }
}
