package ParseTreeVisitor;

import antlr.ArrayOperationsBaseVisitor;
import antlr.ArrayOperationsParser;
import evaluationVisitor.Variable;
import model.Program;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AntlrToProgram extends ArrayOperationsBaseVisitor<Program> {

    // public so ArrayLanguageApp can read errors and pass symbolTable to the eval
    // visitor
    public List<String> semanticErrors = new ArrayList<>();
    public HashMap<String, Variable<?>> symbolTable = new HashMap<>();

    @Override
    public Program visitProgram(ArrayOperationsParser.ProgramContext ctx) {
        Program prog = new Program();

        // helper visitor — share the same semanticErrors list and symbolTable
        AntlrToInstruction instructionVisitor = new AntlrToInstruction(semanticErrors, symbolTable);

        for (int i = 0; i < ctx.getChildCount() - 1; i++) {
            prog.addInstruction(instructionVisitor.visit(ctx.getChild(i)));
        }

        return prog;
    }
}
