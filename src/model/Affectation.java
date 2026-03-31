package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

public class Affectation<T> extends Instruction<T>{

    private String id;
    private T value;

    public Affectation(String id, T value) {
        super();
        this.id = id;
        this.value = value;
    }

    public String getId() {
        return this.id;
    }

    public T getValue() {
        return this.value;
    }

    @Override
    public Object accept(ArrayOperationsEvaluationVisitor<?> visitor) {
        return visitor.visit(this);
    }
}
