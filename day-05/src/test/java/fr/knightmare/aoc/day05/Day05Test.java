package fr.knightmare.aoc.day05;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigInteger;
import java.util.Set;

import org.junit.jupiter.api.Test;

import fr.knightmare.aoc.day05.solver.Part1;
import fr.knightmare.aoc.day05.solver.Part2;

class Day05Test {

	private static final String TEST_INPUT = "[9] [*9] [/2] [1->9] [oct] [bksp]";

	@Test
	void testPart1() {
		final var buttonLabelSet = Set.of(TEST_INPUT.split(" "));
		assertEquals(new BigInteger("4268"), Part1.solve(buttonLabelSet));
	}
	
	@Test
	void testPart2() {
		final var buttonLabelSet = Set.of(TEST_INPUT.split(" "));
		assertEquals(new BigInteger("35332647"), Part2.solve(buttonLabelSet));
	}

}
