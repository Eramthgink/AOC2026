package fr.knightmare.aoc.day03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import fr.knightmare.aoc.day03.solver.Part1;
import fr.knightmare.aoc.day03.solver.Part2;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Day03 {

	public static final String WAYPOINTS_PATTERN = "roygbv";
	
	public void solve() throws Exception {
		
		final char[][] input = loadGrid("/data/input.txt");
		
		System.out.println("Advent of Code - Day 02");
        System.out.println("-----------------------");
        
        System.out.println("Part 1: " + Part1.solve(input));
        System.out.println("Part 2: " + Part2.solve(input));
        
	}
	
	private static char[][] loadGrid(String resource) throws IOException {
        InputStream in = Day03.class.getResourceAsStream(resource);
        if (in == null) {
            throw new IOException("Ressource introuvable : " + resource);
        }
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(in, StandardCharsets.UTF_8))) {
            return reader.lines()
                    .map(String::toCharArray)
                    .toArray(char[][]::new);
        }
    }
	
}
