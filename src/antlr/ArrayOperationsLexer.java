// Generated from /home/rutile/cours/S6/AnalyseSyntaxique/projetVect/src/antlr/ArrayOperations.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class ArrayOperationsLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, INT=6, SUM=7, PROD=8, MAX=9, MIN=10, 
		SORT=11, SECONDMIN=12, SECONDMAX=13, MEDIAN=14, INTERSECTION=15, UNION=16, 
		DIFFERENCE=17, ARRAY_TYPE=18, INT_TYPE=19, PRINT=20, ID=21, WS=22;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"T__0", "T__1", "T__2", "T__3", "T__4", "INT", "SUM", "PROD", "MAX", 
			"MIN", "SORT", "SECONDMIN", "SECONDMAX", "MEDIAN", "INTERSECTION", "UNION", 
			"DIFFERENCE", "ARRAY_TYPE", "INT_TYPE", "PRINT", "ID", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "';'", "'='", "'['", "','", "']'", null, "'sum'", "'prod'", "'max'", 
			"'min'", "'sort'", "'secondmin'", "'secondmax'", "'median'", "'intersect'", 
			"'union'", "'difference'", "'array'", "'int'", "'print'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, "INT", "SUM", "PROD", "MAX", "MIN", 
			"SORT", "SECONDMIN", "SECONDMAX", "MEDIAN", "INTERSECTION", "UNION", 
			"DIFFERENCE", "ARRAY_TYPE", "INT_TYPE", "PRINT", "ID", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public ArrayOperationsLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "ArrayOperations.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0016\u00ab\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014"+
		"\u0002\u0015\u0007\u0015\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005;\b\u0005\n\u0005\f\u0005"+
		">\t\u0005\u0003\u0005@\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0014\u0001\u0014\u0005\u0014\u00a0\b\u0014\n\u0014\f\u0014"+
		"\u00a3\t\u0014\u0001\u0015\u0004\u0015\u00a6\b\u0015\u000b\u0015\f\u0015"+
		"\u00a7\u0001\u0015\u0001\u0015\u0000\u0000\u0016\u0001\u0001\u0003\u0002"+
		"\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011\t\u0013"+
		"\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e\u001d\u000f\u001f\u0010!\u0011"+
		"#\u0012%\u0013\'\u0014)\u0015+\u0016\u0001\u0000\u0005\u0001\u000019\u0001"+
		"\u000009\u0001\u0000az\u0004\u000009AZ__az\u0003\u0000\t\n\r\r  \u00ae"+
		"\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000"+
		"\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000"+
		"\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000"+
		"\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011"+
		"\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015"+
		"\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019"+
		"\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d"+
		"\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001"+
		"\u0000\u0000\u0000\u0000#\u0001\u0000\u0000\u0000\u0000%\u0001\u0000\u0000"+
		"\u0000\u0000\'\u0001\u0000\u0000\u0000\u0000)\u0001\u0000\u0000\u0000"+
		"\u0000+\u0001\u0000\u0000\u0000\u0001-\u0001\u0000\u0000\u0000\u0003/"+
		"\u0001\u0000\u0000\u0000\u00051\u0001\u0000\u0000\u0000\u00073\u0001\u0000"+
		"\u0000\u0000\t5\u0001\u0000\u0000\u0000\u000b?\u0001\u0000\u0000\u0000"+
		"\rA\u0001\u0000\u0000\u0000\u000fE\u0001\u0000\u0000\u0000\u0011J\u0001"+
		"\u0000\u0000\u0000\u0013N\u0001\u0000\u0000\u0000\u0015R\u0001\u0000\u0000"+
		"\u0000\u0017W\u0001\u0000\u0000\u0000\u0019a\u0001\u0000\u0000\u0000\u001b"+
		"k\u0001\u0000\u0000\u0000\u001dr\u0001\u0000\u0000\u0000\u001f|\u0001"+
		"\u0000\u0000\u0000!\u0082\u0001\u0000\u0000\u0000#\u008d\u0001\u0000\u0000"+
		"\u0000%\u0093\u0001\u0000\u0000\u0000\'\u0097\u0001\u0000\u0000\u0000"+
		")\u009d\u0001\u0000\u0000\u0000+\u00a5\u0001\u0000\u0000\u0000-.\u0005"+
		";\u0000\u0000.\u0002\u0001\u0000\u0000\u0000/0\u0005=\u0000\u00000\u0004"+
		"\u0001\u0000\u0000\u000012\u0005[\u0000\u00002\u0006\u0001\u0000\u0000"+
		"\u000034\u0005,\u0000\u00004\b\u0001\u0000\u0000\u000056\u0005]\u0000"+
		"\u00006\n\u0001\u0000\u0000\u00007@\u00050\u0000\u00008<\u0007\u0000\u0000"+
		"\u00009;\u0007\u0001\u0000\u0000:9\u0001\u0000\u0000\u0000;>\u0001\u0000"+
		"\u0000\u0000<:\u0001\u0000\u0000\u0000<=\u0001\u0000\u0000\u0000=@\u0001"+
		"\u0000\u0000\u0000><\u0001\u0000\u0000\u0000?7\u0001\u0000\u0000\u0000"+
		"?8\u0001\u0000\u0000\u0000@\f\u0001\u0000\u0000\u0000AB\u0005s\u0000\u0000"+
		"BC\u0005u\u0000\u0000CD\u0005m\u0000\u0000D\u000e\u0001\u0000\u0000\u0000"+
		"EF\u0005p\u0000\u0000FG\u0005r\u0000\u0000GH\u0005o\u0000\u0000HI\u0005"+
		"d\u0000\u0000I\u0010\u0001\u0000\u0000\u0000JK\u0005m\u0000\u0000KL\u0005"+
		"a\u0000\u0000LM\u0005x\u0000\u0000M\u0012\u0001\u0000\u0000\u0000NO\u0005"+
		"m\u0000\u0000OP\u0005i\u0000\u0000PQ\u0005n\u0000\u0000Q\u0014\u0001\u0000"+
		"\u0000\u0000RS\u0005s\u0000\u0000ST\u0005o\u0000\u0000TU\u0005r\u0000"+
		"\u0000UV\u0005t\u0000\u0000V\u0016\u0001\u0000\u0000\u0000WX\u0005s\u0000"+
		"\u0000XY\u0005e\u0000\u0000YZ\u0005c\u0000\u0000Z[\u0005o\u0000\u0000"+
		"[\\\u0005n\u0000\u0000\\]\u0005d\u0000\u0000]^\u0005m\u0000\u0000^_\u0005"+
		"i\u0000\u0000_`\u0005n\u0000\u0000`\u0018\u0001\u0000\u0000\u0000ab\u0005"+
		"s\u0000\u0000bc\u0005e\u0000\u0000cd\u0005c\u0000\u0000de\u0005o\u0000"+
		"\u0000ef\u0005n\u0000\u0000fg\u0005d\u0000\u0000gh\u0005m\u0000\u0000"+
		"hi\u0005a\u0000\u0000ij\u0005x\u0000\u0000j\u001a\u0001\u0000\u0000\u0000"+
		"kl\u0005m\u0000\u0000lm\u0005e\u0000\u0000mn\u0005d\u0000\u0000no\u0005"+
		"i\u0000\u0000op\u0005a\u0000\u0000pq\u0005n\u0000\u0000q\u001c\u0001\u0000"+
		"\u0000\u0000rs\u0005i\u0000\u0000st\u0005n\u0000\u0000tu\u0005t\u0000"+
		"\u0000uv\u0005e\u0000\u0000vw\u0005r\u0000\u0000wx\u0005s\u0000\u0000"+
		"xy\u0005e\u0000\u0000yz\u0005c\u0000\u0000z{\u0005t\u0000\u0000{\u001e"+
		"\u0001\u0000\u0000\u0000|}\u0005u\u0000\u0000}~\u0005n\u0000\u0000~\u007f"+
		"\u0005i\u0000\u0000\u007f\u0080\u0005o\u0000\u0000\u0080\u0081\u0005n"+
		"\u0000\u0000\u0081 \u0001\u0000\u0000\u0000\u0082\u0083\u0005d\u0000\u0000"+
		"\u0083\u0084\u0005i\u0000\u0000\u0084\u0085\u0005f\u0000\u0000\u0085\u0086"+
		"\u0005f\u0000\u0000\u0086\u0087\u0005e\u0000\u0000\u0087\u0088\u0005r"+
		"\u0000\u0000\u0088\u0089\u0005e\u0000\u0000\u0089\u008a\u0005n\u0000\u0000"+
		"\u008a\u008b\u0005c\u0000\u0000\u008b\u008c\u0005e\u0000\u0000\u008c\""+
		"\u0001\u0000\u0000\u0000\u008d\u008e\u0005a\u0000\u0000\u008e\u008f\u0005"+
		"r\u0000\u0000\u008f\u0090\u0005r\u0000\u0000\u0090\u0091\u0005a\u0000"+
		"\u0000\u0091\u0092\u0005y\u0000\u0000\u0092$\u0001\u0000\u0000\u0000\u0093"+
		"\u0094\u0005i\u0000\u0000\u0094\u0095\u0005n\u0000\u0000\u0095\u0096\u0005"+
		"t\u0000\u0000\u0096&\u0001\u0000\u0000\u0000\u0097\u0098\u0005p\u0000"+
		"\u0000\u0098\u0099\u0005r\u0000\u0000\u0099\u009a\u0005i\u0000\u0000\u009a"+
		"\u009b\u0005n\u0000\u0000\u009b\u009c\u0005t\u0000\u0000\u009c(\u0001"+
		"\u0000\u0000\u0000\u009d\u00a1\u0007\u0002\u0000\u0000\u009e\u00a0\u0007"+
		"\u0003\u0000\u0000\u009f\u009e\u0001\u0000\u0000\u0000\u00a0\u00a3\u0001"+
		"\u0000\u0000\u0000\u00a1\u009f\u0001\u0000\u0000\u0000\u00a1\u00a2\u0001"+
		"\u0000\u0000\u0000\u00a2*\u0001\u0000\u0000\u0000\u00a3\u00a1\u0001\u0000"+
		"\u0000\u0000\u00a4\u00a6\u0007\u0004\u0000\u0000\u00a5\u00a4\u0001\u0000"+
		"\u0000\u0000\u00a6\u00a7\u0001\u0000\u0000\u0000\u00a7\u00a5\u0001\u0000"+
		"\u0000\u0000\u00a7\u00a8\u0001\u0000\u0000\u0000\u00a8\u00a9\u0001\u0000"+
		"\u0000\u0000\u00a9\u00aa\u0006\u0015\u0000\u0000\u00aa,\u0001\u0000\u0000"+
		"\u0000\u0005\u0000<?\u00a1\u00a7\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}