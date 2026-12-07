package fr.knightmare.aoc.day04.solver;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Part1 {

	public static int solve(final String[] barcodeArray) {
		return Stream.of(barcodeArray).mapToInt(Part1::findMinPeriod).sum();
	}

	private static int findMinPeriod(final String barcode) {

		final int[] knownPositions = IntStream.range(0, barcode.length()).filter(i -> '?' != barcode.charAt(i))
				.toArray();

		List<Integer> distance = new ArrayList<>();
		for (int i = 0; i < knownPositions.length; i++) {
			for (int j = i + 1; j < knownPositions.length; j++) {
				if(barcode.charAt(knownPositions[i]) != barcode.charAt(knownPositions[j])) {
					distance.add(knownPositions[j] - knownPositions[i]);
				}
			}
		}

		var p = 1;
		while (p <= barcode.length() ) {
			
			var valid = true;
			for (final var d : distance) {
				valid = valid && d % p != 0;
			}

			if(valid) {
				return p;
			}
			
			p++;
		}

		return -1;

	}

}
