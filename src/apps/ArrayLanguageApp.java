package apps;

import ParseTreeVisitor.AntlrToProgram;
import antlr.ArrayOperationsLexer;
import antlr.ArrayOperationsParser;
import evaluationVisitor.InstructionProcessorVisitor;
import model.Program;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import evaluationVisitor.SyntaxErrorListener;

import java.io.IOException;

public class ArrayLanguageApp {

    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("Usage: file name\n");
        } else {
            String fileName = args[0];
            // build the parser
            ArrayOperationsParser parser = getParser(fileName);
            // parse the program (entry rule)
            ParseTree tree = parser.program();

            if (!SyntaxErrorListener.hasError) {
                // build the visitor that produces the model
                AntlrToProgram inputVisitor = new AntlrToProgram();
                // visit the tree
                Program programModel = inputVisitor.visit(tree);

                // pass semanticErrors and symbolTable to the evaluation visitor
                InstructionProcessorVisitor evalVisitor = new InstructionProcessorVisitor(
                        inputVisitor.symbolTable,
                        inputVisitor.semanticErrors);
                evalVisitor.visit(programModel);
            }
        }
    }

    // helper method, the same for every grammar
    private static ArrayOperationsParser getParser(String fileName) {
        ArrayOperationsParser parser = null;

        try {
            CharStream input = CharStreams.fromFileName(fileName);
            ArrayOperationsLexer lexer = new ArrayOperationsLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            parser = new ArrayOperationsParser(tokens);

            // add the syntax error listener
            parser.removeErrorListeners();
            parser.addErrorListener(new SyntaxErrorListener());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return parser;
    }
}
