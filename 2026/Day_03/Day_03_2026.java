package Day_03;

import java.awt.Point;
import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import Globals.ResourceLoader;

public class Day_03_2026 {
	public static void main(String[] args) {
		long result1 = 0;
		long result2 = 0;
		List<String> lines = ResourceLoader.getContentAsLines("2026", "Day_03" + File.separator + "Input.txt");

		int xMax = lines.get(0).length();
		int yMax = lines.size();

		Set<Point> trees = new HashSet<>();

		for (int y = 0; y < lines.size(); y++) {
			char[] chars = lines.get(y).toCharArray();
			for (int x = 0; x < chars.length; x++) {
				if (chars[x] == '#')
					trees.add(new Point(x, y));
			}
		}

		for (Point point : trees) {
			int counter = 1;

			while (true) {
				Point pointXYToCheck = new Point(point.x + counter, point.y + counter);
				Point pointXToCheck = new Point(point.x + counter, point.y);
				Point pointYToCheck = new Point(point.x, point.y + counter);
				if (pointXYToCheck.x >= xMax || pointXYToCheck.y >= yMax) {
					break;
				}
				if (trees.contains(pointXYToCheck) && trees.contains(pointXToCheck) && trees.contains(pointYToCheck)) {
					result1++;
				}
				counter++;
			}
		}

		System.out.println("Result 1: " + result1);
		
		Set<Square> squares = new HashSet<>();

		for (Point a : trees) {
			for (Point b : trees) {
				if (a.equals(b)) {
					continue;
				}
				if (a.x > b.x || (a.x == b.x && a.y > b.y)) {
					continue;
				}

				Point diff = pointDiff(a, b);

				Point rotated1 = new Point(-diff.y, diff.x);
				Point rotated2 = new Point(diff.y, -diff.x);
				
				checkSquare(a, b, rotated1, trees, squares);
				checkSquare(a, b, rotated2, trees, squares);
				
			}
		}

		result2 = squares.size();
		
		System.out.println("Result 2: " + result2);
	}

	private static Point pointDiff(Point a, Point b) {
		return new Point(b.x - a.x, b.y - a.y);
	}
	
	private static void checkSquare(
	        Point a, Point b, Point rotation,
	        Set<Point> trees, Set<Square> squares) {

	    Point c = new Point(b.x + rotation.x, b.y + rotation.y);
	    Point d = new Point(a.x + rotation.x, a.y + rotation.y);

	    if (trees.contains(c) && trees.contains(d)) {
	        squares.add(new Square(a, b, c, d));
	    }
	}
	
	private static class Square {
		private Set<Point> points;

		public Square(Point a, Point b, Point c, Point d) {
			
			points = new HashSet<>();
			points.add(a);
			points.add(b);
			points.add(c);
			points.add(d);
		}
		
		
		@Override
		public boolean equals(Object obj) {
		    if (this == obj) return true;
		    if (!(obj instanceof Square other)) return false;

		    return this.points.equals(other.points);
		}
		
		@Override
		public int hashCode() {
			return points.hashCode();
		}
	}
}
