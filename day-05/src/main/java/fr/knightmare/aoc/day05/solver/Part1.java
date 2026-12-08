package fr.knightmare.aoc.day05.solver;

import static java.math.BigInteger.ZERO;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.function.UnaryOperator;

import fr.knightmare.aoc.day05.ButtonType;

public class Part1 {

	public static BigInteger solve(final Set<String> buttonLabelSet) {

		final Set<BigInteger> reachableTimeSet = new HashSet<>();
		reachableTimeSet.add(ZERO);
		
		final var buttonOperationList = buttonLabelSet.stream().map(Part1::createButtonOperation).toList();
		
		for(int i = 0; i<3; i++) {
			final var temp = new ArrayList<BigInteger>(reachableTimeSet);
			for(final BigInteger displayed : temp) {
				buttonOperationList.stream().map(op -> op.apply(displayed)).forEach(reachableTimeSet::add);
			}
		}
		
		return reachableTimeSet.stream().reduce(ZERO, BigInteger::add);
		
	}

	private static UnaryOperator<BigInteger> createButtonOperation(final String buttonLabel){
		for(final var buttonType : ButtonType.values()) {
			final var matcher = buttonType.mask().matcher(buttonLabel);
			if(matcher.matches()) {
				return buttonType.operationFactory().apply(matcher.toMatchResult());
			}
		}
		throw new IllegalArgumentException("No matching button type for label [" + buttonLabel + "]");
	}
	
}
