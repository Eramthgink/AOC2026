package fr.knightmare.aoc.day03.solver;

import java.util.ArrayList;
import java.util.List;

import fr.knightmare.aoc.day03.tools.Position;

public class Part2 {

	public static int solve(final char[][] forestMap) {

		final var treeList = findTrees(forestMap);

		var nbFoundSquares = 0;
		for (int i = 0; i < treeList.size(); i++) {

			final var tree = treeList.get(i);

			for (int j = i + 1; j < treeList.size(); j++) {

				final var nextTree = treeList.get(j);
				final var vector = new int[] { nextTree.x() - tree.x(), nextTree.y() - tree.y() };

				if (vector[0] > 0 && hasTreesInSquare(tree, vector, forestMap)) {
					nbFoundSquares++;
				}

			}

		}

		return nbFoundSquares;
	}

	private static List<Position> findTrees(final char[][] forestMap) {
		final List<Position> trees = new ArrayList<>();
		for (int y = 0; y < forestMap.length; y++) {
			for (int x = 0; x < forestMap[y].length; x++) {
				if (forestMap[y][x] == '#') {
					trees.add(new Position(x, y));
				}
			}
		}
		return trees;
	}

	//	 Square vertex positions:
	//		vector (a, b)
	//		A(Ax, Ay)
	//		B(Ax+a, Ay+b)
	//		C(Bx-b, By+a)
	//		D(Cx-a, Cy-b)
	//	 hence, after expansion:
	//		A(Ax, Ay)
	//		B(Ax+a, Ay+b)
	//		C(Ax+a-b, Ay+b+a)
	//		D(Ax-b, Ay+a)
	private static boolean hasTreesInSquare(final Position position, final int[] vector, final char[][] forestMap) {

		final var positionC = new Position(position.x() + vector[0] - vector[1], position.y() + vector[0] + vector[1]);
		final var positionD = new Position(position.x() - vector[1], position.y() + vector[0]);

		return isTree(positionC, forestMap) && isTree(positionD, forestMap);

	}

	private static boolean isTree(final Position position, final char[][] forestMap) {
		final var y = position.y();
		final var x = position.x();
		return y >= 0 && y < forestMap.length && x >= 0 && x < forestMap[y].length && forestMap[y][x] == '#';
	}

}
