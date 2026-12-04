package fr.knightmare.aoc.day03.solver;

import java.util.stream.IntStream;

public class Part1 {

	public static int solve(final char[][] forestMap) {

		final int[][] treePositions = new int[forestMap.length][];
		for (int y = 0; y < forestMap.length; y++) {
			final var row = y;
			treePositions[y] = IntStream.range(0, forestMap[row].length).filter(x -> forestMap[row][x] == '#')
					.toArray();
		}

		var nbSquarePlantedTrees = 0;
		for (int y = 0; y < treePositions.length; y++) {
			nbSquarePlantedTrees += countSquarePlantedTreesInRow(y, treePositions[y], forestMap);
		}

		return nbSquarePlantedTrees;
	}

	private static int countSquarePlantedTreesInRow(int rowNumber, int[] treesInRow, char[][] forestMap) {

		int nbFoundSquares = 0;
		for (int i = 0; i < treesInRow.length - 1; i++) {
			
			for (int j = i + 1; j < treesInRow.length; j++) {
				
				final var distance = treesInRow[j] - treesInRow[i];
				final int targetRow = rowNumber + distance;
				
				if (targetRow >= forestMap.length) {
					break;
				}

				final var distantTreeRow = forestMap[targetRow];
				if (distantTreeRow[treesInRow[i]] == '#' && distantTreeRow[treesInRow[j]] == '#') {
					nbFoundSquares++;
				}
			}
		}

		return nbFoundSquares;
	}

}
