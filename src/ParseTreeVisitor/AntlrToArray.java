package ParseTreeVisitor;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;

import java.util.ArrayList;

public class AntlrToArray extends ArrayOperationsBaseVisitor<ArrayList<Integer>> {
    @Override
    public ArrayList<Integer> visitArray(ArrayOperationsParser.ArrayContext ctx) {
        ArrayList<Integer> array = new ArrayList<>();

        for (int i = 1; i <= ctx.getChildCount()-2; i += 2) {
            String numText = ctx.getChild(i).getText();
            Integer num = Integer.parseInt(numText);
            array.add(num);
        }
        return array;
    }
}
