package model;

import java.util.ArrayList;

/**
 * Root class for complex operations (2 operands)
 */
public abstract class ComplexOp<R> extends Instruction<R> {

    // operands
    private ArrayList<Integer> op1;
    private ArrayList<Integer> op2;

    private String resultType;

    public ComplexOp() {
        op1 = new ArrayList<>();
        op2 = new ArrayList<>();
    }

    public void setOp1(ArrayList<Integer> op1) {
        this.op1 = op1;
    }

    public void setOp2(ArrayList<Integer> op2) {
        this.op2 = op2;
    }

    public ArrayList<Integer> getOp1() {
        return op1;
    }

    public ArrayList<Integer> getOp2() {
        return op2;
    }

    public void setResultType(String resultType) {
        this.resultType = resultType;
    }
}
