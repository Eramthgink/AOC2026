package fr.knightmare.aoc.day02;

import java.nio.file.Files;
import java.nio.file.Path;

import fr.knightmare.aoc.day02.solver.Part1;
import fr.knightmare.aoc.day02.solver.Part2;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Day02 {

	public static final String WAYPOINTS_PATTERN = "roygbv";
	
	public void solve() throws Exception {
		
		final var inputUrl = getClass().getClassLoader().getResource("data/input.txt");
		
		final String input = Files.readString(Path.of(inputUrl.toURI()));
		
		System.out.println("Advent of Code - Day 02");
        System.out.println("-----------------------");
        
        System.out.println("Part 1: " + Part1.solve(input));
        System.out.println("Part 2: " + Part2.solve(input));
        
	}
	
}
