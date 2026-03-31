package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SecondMin extends SimpleOp<Integer> {

    public SecondMin() {
        super();
    }

    public Integer getResult() {
        if (getData().size() < 2) return null;
        List<Integer> sorted = new ArrayList<>(getData());
        Collections.sort(sorted);
        return sorted.get(1);
    }

    @Override
    public String toString() {
        return "secondmin " + this.getData().toString();
    }

    @Override
    public Integer accept(ArrayOperationsEvaluationVisitor<?> visitor) { 
        return (Integer) visitor.visit(this); 
    }
}
