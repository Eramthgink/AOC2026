package fr.knightmare.aoc.day04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import fr.knightmare.aoc.day04.solver.Part1;
import fr.knightmare.aoc.day04.solver.Part2;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Day04 {

	public void solve() throws Exception {
		
		final String[] input = loadBarcodes("/data/input.txt");
		
		System.out.println("Advent of Code - Day 04");
        System.out.println("-----------------------");
        
        System.out.println("Part 1: " + Part1.solve(input));
        System.out.println("Part 2: " + Part2.solve(Stream.of(input).collect(Collectors.joining())));
        
	}
	
	private static String[] loadBarcodes(final String resource) throws IOException {
        InputStream in = Day04.class.getResourceAsStream(resource);
        if (in == null) {
            throw new IOException("Resource not found : " + resource);
        }
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(in, StandardCharsets.UTF_8))) {
            return reader.lines().toArray(String[]::new);
        }
    }
	
}
