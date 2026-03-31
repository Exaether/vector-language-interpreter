package apps;

import ParseTreeVisitor.AntlrToProgram;
import antlr.ArrayOperationsLexer;
import antlr.ArrayOperationsParser;
import model.Instruction;
import model.Program;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import evaluationVisitor.SyntaxErrorListener;

import java.io.IOException;

public class ProduceTheModel {

    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("Usage: file name\n");
        } else {
            String fileName = args[0];
            // get the parser with the helper method
            ArrayOperationsParser parser = getParser(fileName);
            // build the parse tree (begin parsing at input rule 'command’)
            ParseTree tree = parser.program();

            if (!SyntaxErrorListener.hasError) {
                System.out.println(tree.toStringTree(parser));
                // build the visitor
                AntlrToProgram inputVisitor = new AntlrToProgram();
                // use this visitor to visit the parse tree
                // this visitor produce a Model object
                Program programModel = inputVisitor.visit(tree);
                //Print the model
                System.out.println("The model printed using toString of the Model classes:");
                System.out.println(programModel.instructions);
            }
        }
    }

    // helper method, the same for every grammar
    /*
     * Here the type of parser and lexer are specific to the
     * grammar name expressionprefixe.g4
     */
    private static ArrayOperationsParser getParser(String fileName) {
        ArrayOperationsParser parser = null;

        try {
            CharStream input = CharStreams.fromFileName(fileName);
            // build the lexer (tokenizer)
            ArrayOperationsLexer lexer = new ArrayOperationsLexer(input);
            // produce the list of tokens
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            // initialize parser on the tokens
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
