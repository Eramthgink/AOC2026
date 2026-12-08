package fr.knightmare.aoc.day05;

import static java.math.BigInteger.TEN;

import java.math.BigInteger;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public enum ButtonType {

	APPEND("\\[(\\d+)\\]", match -> displayed -> new BigInteger(displayed.toString().concat(match.group(1)))),
	MULTIPLY("\\[\\*(\\d+)\\]", match -> displayed -> displayed.multiply(new BigInteger(match.group(1)))),
	DIVIDE("\\[/(\\d+)\\]", match -> displayed -> displayed.divide(new BigInteger(match.group(1)))),
	REPLACE("\\[(\\d+)->(\\d+)\\]", match -> displayed -> new BigInteger(displayed.toString().replace(match.group(1), match.group(2)))),
	TO_OCTAL("\\[oct\\]", _ -> displayed -> new BigInteger(displayed.toString(8))),
	REMOVE_LAST_DIGIT("\\[bksp\\]", _ -> displayed -> displayed.divide(TEN));
	
	private Pattern mask;
	private final Function<MatchResult, UnaryOperator<BigInteger>> operationFactory;
	
	private ButtonType(final String mask, final Function<MatchResult, UnaryOperator<BigInteger>> operationFactory) {
		this.mask = Pattern.compile(mask);
		this.operationFactory = operationFactory;
	}
	
	public Pattern mask() {
		return this.mask;
	}
	
	public Function<MatchResult, UnaryOperator<BigInteger>> operationFactory(){
		return this.operationFactory;
	}
	
}
