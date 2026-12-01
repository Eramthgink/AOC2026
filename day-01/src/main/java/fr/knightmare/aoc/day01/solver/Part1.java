package fr.knightmare.aoc.day01.solver;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class Part1 {

	public static int solve(final List<Integer> input) {
		
		final var countMap = new TreeMap<Integer, Integer>();
		
		input.forEach(id -> countMap.merge(id, 1, Integer::sum));
		
		return countMap.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()).limit(3).mapToInt(Entry::getKey).reduce(1, Math::multiplyExact);
		
	}
	
}
