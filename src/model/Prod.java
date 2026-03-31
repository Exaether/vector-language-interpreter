package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

public class Prod extends SimpleOp<Integer> {

    public Prod() {
        super();
    }

    public Integer getResult() {
        Integer res = 1;
        for (Integer e: getData()) {
            res *= e;
        }
        return res;
    }

    @Override
    public String toString() {
        return "prod " + this.getData().toString();
    }

    @Override
    public Integer accept(ArrayOperationsEvaluationVisitor<?> visitor) { return visitor.visit(this); }
}
