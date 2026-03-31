package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

import java.util.Collections;

public class Max extends SimpleOp<Integer> {

    public Max() {
        super();
    }

    public Integer getResult() {
        return Collections.max(getData());
    }

    @Override
    public String toString() {
        return "max " + this.getData().toString();
    }

    @Override
    public Integer accept(ArrayOperationsEvaluationVisitor<?> visitor) { return visitor.visit(this); }
}
