package fr.knightmare.aoc.day02.solver;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class Part2Test {

	@ParameterizedTest
	@CsvSource({"rybryb,32", "vrvbvg,33", "groovyyoyo,55", "roygbvroygbvroygbv,103"})
	void test(final String input, final String expected) {
		assertEquals(Integer.valueOf(expected), Part2.solve(input));
	}

}
