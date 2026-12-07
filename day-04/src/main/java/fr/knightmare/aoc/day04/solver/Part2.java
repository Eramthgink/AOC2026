package fr.knightmare.aoc.day04.solver;

import java.util.stream.IntStream;

public class Part2 {

	public static int solve(final String barcode) {

		final int[] knownPositions = IntStream.range(0, barcode.length()).filter(i -> '?' != barcode.charAt(i))
				.toArray();

		boolean[] forbiddenDistances = new boolean[barcode.length()];
		for (int i = 0; i < knownPositions.length; i++) {
			for (int j = i + 1; j < knownPositions.length; j++) {
				if(barcode.charAt(knownPositions[i]) != barcode.charAt(knownPositions[j])) {
					forbiddenDistances[knownPositions[j] - knownPositions[i]] = true;
				}
			}
		}

		int period = 1;
		while(!isValidPeriod(period, forbiddenDistances)) {
			period++;
		}
		
		return period;

	}

	private static boolean isValidPeriod(final int period, final boolean[] forbiddenDistances) {
		
		for(int distance = period; distance < forbiddenDistances.length; distance += period) {
			if(forbiddenDistances[distance]) {
				return false;
			}
		}
		
		return true;
		
	}
	
}
