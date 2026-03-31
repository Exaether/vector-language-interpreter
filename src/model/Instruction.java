package model;

import evaluationVisitor.ArrayOperationsEvaluationVisitor;

/**
 * In case several types of instruction are developed
 */
public abstract class Instruction<R> {

    public abstract Object accept(ArrayOperationsEvaluationVisitor<?> visitor);
}
