package fr.knightmare.aoc.day02.solver;

import static fr.knightmare.aoc.day02.Day02.WAYPOINTS_PATTERN;

public class Part1 {

	public static int solve(final String robotProgram) {
		
		var traveledDistance = 0;
		var robotPosition = 0;
		
		for(final char destination : robotProgram.toCharArray()) {
			
			final var destPosition = WAYPOINTS_PATTERN.indexOf(destination);
			final var offset = Math.floorMod(destPosition - robotPosition, WAYPOINTS_PATTERN.length());
			final var distance = offset != 0 ? offset : WAYPOINTS_PATTERN.length();
			traveledDistance += distance;
			robotPosition = destPosition;
			
		}
		
		return traveledDistance;

	}

}
