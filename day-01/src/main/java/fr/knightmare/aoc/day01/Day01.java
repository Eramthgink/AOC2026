package fr.knightmare.aoc.day01;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import fr.knightmare.aoc.day01.solver.Part1;
import fr.knightmare.aoc.day01.solver.Part2;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Day01 {

	public void solve() {
		
		final var inputUrl = getClass().getClassLoader().getResource("data/input.txt");
		
		List<Integer> input = null;
		try {
			input = Files.lines(Path.of(inputUrl.toURI())).mapToInt(Integer::valueOf).boxed().toList();
		} catch (IOException | URISyntaxException e ) {
			e.printStackTrace();
		}
		
		System.out.println("Advent of Code - Day 01");
        System.out.println("-----------------------");
        
        System.out.println("Part 1: " + Part1.solve(input));
        System.out.println("Part 2: " + Part2.solve(input));
        
	}
	
}
