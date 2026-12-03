package Day_02;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Globals.ResourceLoader;

public class Day_02_2026 {
	public static void main(String[] args) {
		long result1 = 0;
		long result2 = 0;
		List<String> lines = ResourceLoader.getContentAsLines("2026", "Day_02" + File.separator + "Input.txt");

		char[] program = lines.get(0).toCharArray();

		String sequence = "roygbv";

		result1 = valueProgram(program, sequence);

		System.out.println("Result 1: " + result1);

		Map<Character, Integer> charCounts = new HashMap<>();

		for (char c : program) {
			if (!charCounts.containsKey(c)) {
				charCounts.put(c, 0);
			}
			charCounts.put(c, charCounts.get(c) + 1);
		}
		
		String sequenceValued = "rvbgyo";
		
		List<Character> sortedChars = new ArrayList<>(charCounts.keySet());
		
		sortedChars.sort(Comparator.comparingInt(sequenceValued::indexOf));

		StringBuilder sb = new StringBuilder();
		for (Character c : sortedChars) {
			for (int i = 0; i < charCounts.get(c); i++) {
				sb.append(c);
			}
		}
		
		program = sb.toString().toCharArray();
		
		result2 = valueProgram(program, sequence);
		
		System.out.println("Result 2: " + result2);
	}
	
	private static long valueProgram(char[] program, String sequence) {
		int last = 0;
		long result = 0;

		for (char c : program) {
			int current = sequence.indexOf(c);

			int value = (current + sequence.length() - last) % sequence.length();

			result += value == 0 ? 6 : value;

			last = current;
		}
		
		return result;
	}
}
