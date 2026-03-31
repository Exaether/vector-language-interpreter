package evaluationVisitor;

import model.*;

import java.util.ArrayList;

public interface ArrayOperationsEvaluationVisitor<R> {

    R visit(Program program);

    Integer visit(Max max);

    Integer visit(Min min);

    Integer visit(SecondMin secondMin);

    Integer visit(SecondMax secondMax);

    Integer visit(Median median);

    Integer visit(Prod prod);

    ArrayList<Integer> visit(Sort sort);

    Integer visit(Sum sum);

    ArrayList<Integer> visit(Intersection intersection);

    ArrayList<Integer> visit(Union union);

    ArrayList<Integer> visit(Difference difference);


    Object visit(VariableDeclaration<?> varDecl);

    Object visit(Affectation<?> affectation);

    Object visit(VarOut<?> varOut);
}
