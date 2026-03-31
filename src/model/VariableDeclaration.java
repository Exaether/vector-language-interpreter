package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

public class VariableDeclaration<V> extends Instruction<V> {
    private String id;
    private String type;
    private V value;

    public VariableDeclaration(String type, String id, V value) {
        this.type = type;
        this.id = id;
        this.value = value;
    }

    public VariableDeclaration(String type, String id) {
        this.type = type;
        this.id = id;
    }

    public V getValue() {
        return value;
    }

    public String getType() {
        return type;
    }

    public void setValue(V value) {
        this.value = value;
    }

    @Override
    public Object accept(ArrayOperationsEvaluationVisitor<?> visitor) {
        return visitor.visit(this);
    }

}
