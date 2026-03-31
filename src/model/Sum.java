package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

import java.util.Collections;

public class Sum extends SimpleOp<Integer> {
    public Sum() {
        super();
    }

    public Integer getResult() {
        Integer res = 0;
        for (Integer e: getData()) {
            res += e;
        }
        return res;
    }

    @Override
    public String toString() {
        return "sum " + this.getData().toString();
    }

    @Override
    public Integer accept(ArrayOperationsEvaluationVisitor<?> visitor) { return visitor.visit(this); }
}
