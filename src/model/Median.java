package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Median extends SimpleOp<Integer> {

    public Median() {
        super();
    }

    public Integer getResult() {
        if (getData().isEmpty()) return null;
        List<Integer> sorted = new ArrayList<>(getData());
        Collections.sort(sorted);
        int middle = sorted.size() / 2;
        if (sorted.size() % 2 == 1) {
            return sorted.get(middle);
        } else {
            return (sorted.get(middle - 1) + sorted.get(middle)) / 2;
        }
    }

    @Override
    public String toString() {
        return "median " + this.getData().toString();
    }

    @Override
    public Integer accept(ArrayOperationsEvaluationVisitor<?> visitor) { 
        return (Integer) visitor.visit(this); 
    }
}
