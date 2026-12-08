package fr.knightmare.aoc.day05;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

import fr.knightmare.aoc.day05.solver.Part1;
import fr.knightmare.aoc.day05.solver.Part2;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Day05 {

	public void solve() throws Exception {
		
		final Set<String> input = loadButtons("/data/input.txt");
		
		System.out.println("Advent of Code - Day 05");
        System.out.println("-----------------------");
        
        System.out.println("Part 1: " + Part1.solve(input));
        System.out.println("Part 2: " + Part2.solve(input));
        
	}
	
	private static Set<String> loadButtons(final String resource) throws IOException {
        InputStream in = Day05.class.getResourceAsStream(resource);
        if (in == null) {
            throw new IOException("Resource not found : " + resource);
        }
        final var buttonSet = new HashSet<String>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(in, StandardCharsets.UTF_8))) {
        	reader.lines().map(l -> l.split(" ")).map(Set::of).forEach(buttonSet::addAll);
        }
        return buttonSet;
    }
	
}
