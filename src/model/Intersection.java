package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

import java.util.ArrayList;

public class Intersection extends ComplexOp<ArrayList<Integer>> {
    public Intersection() {
        super();
    }

    @Override
    public String toString() {
        return "intersection " + this.getOp1().toString() + " " + this.getOp2().toString();
    }

    public ArrayList<Integer> getResult() {
        ArrayList<Integer> res = new ArrayList<>();
        ArrayList<Integer> data1 = this.getOp1();
        ArrayList<Integer> data2 = this.getOp2();
        for (Integer e : data1) {
            if (data2.contains(e) && !res.contains(e)) {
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
