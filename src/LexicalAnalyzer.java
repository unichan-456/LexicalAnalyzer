import java.util.*;

public class LexicalAnalyzer {

	enum TokenType { KEYWORD, IDENTIFIER, NUMBER, OPERATOR, PUNCTUATION, UNKNOWN }

	static class Token {
		TokenType type;
		String value;

		Token(TokenType t, String v) {
			type = t;
			value = v;
		}

		public String toString() {
			return type + " : " + value;
		}
	}

	static Set<String> KEYWORDS = new HashSet<>(Arrays.asList(
			"int", "float", "if", "else", "while", "return"
	));

	static Set<String> MULTI_OPS = new HashSet<>(Arrays.asList(
			"==", "!=", "<=", ">=", "&&", "||", "++", "--"
	));

	public static List<Token> tokenize(String code) {
		List<Token> tokens = new ArrayList<>();
		int pos = 0;

		while (pos < code.length()) {
			char c = code.charAt(pos);

			if (Character.isWhitespace(c)) {
				pos++;
			}
			else if (Character.isLetter(c)) {
				int start = pos;
				while (pos < code.length() && Character.isLetterOrDigit(code.charAt(pos))) pos++;
				String word = code.substring(start, pos);
				tokens.add(new Token(KEYWORDS.contains(word) ? TokenType.KEYWORD : TokenType.IDENTIFIER, word));
			}
			else if (Character.isDigit(c)) {
				int start = pos;
				while (pos < code.length() && Character.isDigit(code.charAt(pos))) pos++;
				tokens.add(new Token(TokenType.NUMBER, code.substring(start, pos)));
			}
			else if ("+-*/=<>!&|".indexOf(c) >= 0) {
				String two = (pos + 1 < code.length()) ? code.substring(pos, pos + 2) : "";
				if (MULTI_OPS.contains(two)) {
					tokens.add(new Token(TokenType.OPERATOR, two));
					pos += 2;
				} else {
					tokens.add(new Token(TokenType.OPERATOR, String.valueOf(c)));
					pos++;
				}
			}
			else if ("(){};,".indexOf(c) >= 0) {
				tokens.add(new Token(TokenType.PUNCTUATION, String.valueOf(c)));
				pos++;
			}
			else {
				tokens.add(new Token(TokenType.UNKNOWN, String.valueOf(c)));
				pos++;
			}
		}
		return tokens;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the code you want to tokenize (end with an empty line):");

		StringBuilder inputBuilder = new StringBuilder();
		String line;
		while (!(line = scanner.nextLine()).isEmpty()) {
			inputBuilder.append(line).append("\n");
		}

		String code = inputBuilder.toString();

		List<Token> tokens = tokenize(code);
		for (Token t : tokens) {
			System.out.println(t);
		}

		scanner.close();
	}
}