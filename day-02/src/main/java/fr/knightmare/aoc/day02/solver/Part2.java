package fr.knightmare.aoc.day02.solver;

import static fr.knightmare.aoc.day02.Day02.WAYPOINTS_PATTERN;

import java.util.HashMap;

public class Part2 {

	public static int solve(final String robotPath) {

		final var colorMap = new HashMap<Character, Integer>();
		robotPath.chars().mapToObj(c -> (char) c).forEach(c -> colorMap.merge(c, 1, Integer::sum));

		var traveledDistance = 0;
		var currentWaypoint = 'r';

		for (int i = 0; i < WAYPOINTS_PATTERN.length(); i++) {

			final var nextWaypoint = WAYPOINTS_PATTERN.charAt(Math.floorMod(-i, WAYPOINTS_PATTERN.length()));
			
			final var nbWaypoints = colorMap.getOrDefault(nextWaypoint, 0);
			if(nbWaypoints > 0){
				final var offset = Math.floorMod(WAYPOINTS_PATTERN.indexOf(nextWaypoint) - WAYPOINTS_PATTERN.indexOf(currentWaypoint), WAYPOINTS_PATTERN.length());
				final var distance = offset != 0 ? offset : WAYPOINTS_PATTERN.length();
				traveledDistance += distance + ((nbWaypoints-1)*WAYPOINTS_PATTERN.length()); 
				currentWaypoint = nextWaypoint;
			}

			
		}

		return traveledDistance;

	}

}
