package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

import java.util.ArrayList;

public class Union extends ComplexOp<ArrayList<Integer>> {
    public Union() {
        super();
    }

    @Override
    public String toString() {
        return "union " + this.getOp1().toString() + " " + this.getOp2().toString();
    }

    public ArrayList<Integer> getResult() {
        ArrayList<Integer> res = new ArrayList<>(this.getOp1());
        ArrayList<Integer> data2 = this.getOp2();
        for (Integer e : data2) {
            if (!res.contains(e)) {
                res.add(e);
            }
        }
        return res;
    }

    @Override
    public ArrayList<Integer> accept(ArrayOperationsEvaluationVisitor<?> visitor) {
        return (ArrayList<Integer>) visitor.visit(this);
    }
}
