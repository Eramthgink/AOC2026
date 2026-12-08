package fr.knightmare.aoc.day05.solver;

import static java.math.BigInteger.ZERO;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.function.UnaryOperator;

import fr.knightmare.aoc.day05.ButtonType;

public class Part2 {

	public static BigInteger solve(final Set<String> buttonLabelSet) {

		final Set<BigInteger> reachableTimeSet = new HashSet<>();

		final var buttonOperationList = buttonLabelSet.stream().map(Part2::createButtonOperation).toList();

		final var newValues = new HashSet<BigInteger>();
		newValues.add(BigInteger.ZERO);
		
		while (!newValues.isEmpty()) {
			final var temp = new ArrayList<BigInteger>(newValues);
			newValues.clear();
			for (final BigInteger displayed : temp) {
				buttonOperationList.stream()
					.map(op -> safelyApplyOperation(displayed, op))
					.filter(reachableTimeSet::add)
					.forEach(newValues::add);
			}
		}

		return reachableTimeSet.stream().reduce(ZERO, BigInteger::add);

	}

	private static UnaryOperator<BigInteger> createButtonOperation(final String buttonLabel) {
		for (final var buttonType : ButtonType.values()) {
			final var matcher = buttonType.mask().matcher(buttonLabel);
			if (matcher.matches()) {
				return buttonType.operationFactory().apply(matcher.toMatchResult());
			}
		}
		throw new IllegalArgumentException("No matching button type for label [" + buttonLabel + "]");
	}

	private static BigInteger safelyApplyOperation(final BigInteger displayed, UnaryOperator<BigInteger> operation) {
		
		final var operationResult = operation.apply(displayed);
		
		if(operationResult.toString().length() > 4) {
			return displayed;
		} else {
			return operationResult;
		}
		
	}
	
}
