package fr.knightmare.aoc.day03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import fr.knightmare.aoc.day03.solver.Part1;
import fr.knightmare.aoc.day03.solver.Part2;

class Day03Test {

	@ParameterizedTest(name = "{0} -> {1} square(s)")
	@CsvSource({
		"example01.txt, 1",
		"example02.txt, 1",
		"example03.txt, 1",
		"example04.txt, 1",
		"example05.txt, 2",
		"example06.txt, 2",
		"example07.txt, 2",
		"example08.txt, 2",
		"example09.txt, 5",
		"example10.txt, 30"
	})
	void part1(final String fileName, final int expectedSquares) throws IOException {
		assertEquals(expectedSquares, Part1.solve(loadForestMap(fileName)));
	}

	@ParameterizedTest(name = "{0} -> {1} square(s)")
	@CsvSource({
		"example01.txt, 1",
		"example11.txt, 1",
		"example12.txt, 1",
		"example13.txt, 1",
		"example14.txt, 6",
		"example15.txt, 6",
		"example04.txt, 5",
		"example16.txt, 196"
	})
	void part2(final String fileName, final int expectedSquares) throws IOException {
		assertEquals(expectedSquares, Part2.solve(loadForestMap(fileName)));
	}

	private static char[][] loadForestMap(final String fileName) throws IOException {
		final InputStream in = Day03Test.class.getResourceAsStream("/data/examples/" + fileName);
		if (in == null) {
			throw new IOException("Ressource not found : " + fileName);
		}
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
			return reader.lines()
					.map(String::toCharArray)
					.toArray(char[][]::new);
		}
	}
}