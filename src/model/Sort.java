package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

import java.util.ArrayList;
import java.util.Collections;

public class Sort extends SimpleOp<ArrayList<Integer>> {

    public Sort() {
        super();
    }

    public ArrayList<Integer> getResult() {
        ArrayList<Integer> res = new ArrayList<Integer>(getData());
        Collections.sort(res);
        return res;
    }

    @Override
    public String toString() {
        return "sort " + this.getData().toString();
    }

    @Override
    public ArrayList<Integer> accept(ArrayOperationsEvaluationVisitor<?> visitor) { return visitor.visit(this); }
}
