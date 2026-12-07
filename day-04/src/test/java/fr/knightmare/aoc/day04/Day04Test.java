package fr.knightmare.aoc.day04;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import fr.knightmare.aoc.day04.solver.Part1;
import fr.knightmare.aoc.day04.solver.Part2;

class Day04Test {

	@ParameterizedTest(name = "{0} -> {1} instruction(s)")
	@CsvSource({ "o??v???y, 5", "??bg?v??, 4", "??b?????, 1" })
	void test(final String barcode, final int expectedInstructionNb) {
		assertEquals(expectedInstructionNb, Part1.solve(new String[] { barcode }));
	}

	@Test
	void test() throws Exception {

		String[] input = null;
		InputStream in = Day04.class.getResourceAsStream("/data/example.txt");
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
			input = reader.lines().toArray(String[]::new);
		}
		
		assertEquals(16, Part1.solve(input));
		
	}
	
	@ParameterizedTest(name = "{0} -> {1} instruction(s)")
	@CsvSource({ "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r, 16"})
	void testPart2(final String barcode, final int expectedInstructionNb) {
		assertEquals(expectedInstructionNb, Part2.solve(barcode));
	}

}