package model;

import java.util.ArrayList;

/**
 * Root class for simple operations
 */
public abstract class SimpleOp<R> extends Instruction<R> {

    // operator not needed because instruction name tells the name of the operator
    // array the operation is performed on
    private ArrayList<Integer> data;
    private String resultType;

    public SimpleOp() {
        data = new ArrayList<>();
    }

    public void setData(ArrayList<Integer> data) {
        this.data = data;
    }

    public ArrayList<Integer> getData() {
        return data;
    }

    public void setResultType(String resultType) {
        this.resultType = resultType;
    }
}
