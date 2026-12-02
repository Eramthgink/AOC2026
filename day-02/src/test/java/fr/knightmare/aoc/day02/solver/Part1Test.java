package fr.knightmare.aoc.day02.solver;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class Part1Test {

	@ParameterizedTest
	@CsvSource({"obbvb,16", "roygbv,11", "vbgyor,30", "vvvvvv,35"})
	void test(final String input, final String expected) {
		assertEquals(Integer.valueOf(expected), Part1.solve(input));
	}

}
