package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

import java.util.Collections;

public class Min extends SimpleOp<Integer> {

    public Min() {
        super();
    }

    public Integer getResult() {
        return Collections.min(getData());
    }

    @Override
    public String toString() {
        return "min " + this.getData().toString();
    }

    @Override
    public Integer accept(ArrayOperationsEvaluationVisitor<?> visitor) { return visitor.visit(this); }
}
