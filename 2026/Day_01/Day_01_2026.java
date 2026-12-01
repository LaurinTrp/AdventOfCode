package Day_01;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import Globals.ResourceLoader;

public class Day_01_2026 {
	public static void main(String[] args) {
		long result1 = 0;
		long result2 = 0;
		List<String> lines = ResourceLoader.getContentAsLines("2026", "Day_01" + File.separator + "Input.txt");

		Map<Integer, Integer> numbers = new HashMap<>();

		for (String line : lines) {
			int value = Integer.parseInt(line);
			if (numbers.containsKey(value)) {
				numbers.put(value, numbers.get(value) + 1);
				continue;
			}
			numbers.put(value, 1);
		}

		Map<Integer, Integer> sortedDesc = numbers.entrySet().stream()
		    .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
		    .limit(3)
		    .collect(Collectors.toMap(
		        Map.Entry::getKey, Map.Entry::getValue,
		        (a, b) -> a, LinkedHashMap::new
		    ));
		
		
		result1 = sortedDesc.keySet().stream().reduce(1, (subtotal, element) -> subtotal * element);

		System.out.println("Result 1: " + result1);
		
		Map<Integer, Integer> sortedAsc = numbers.entrySet().stream()
			    .sorted(Map.Entry.<Integer, Integer>comparingByValue())
			    .limit(3)
			    .collect(Collectors.toMap(
			        Map.Entry::getKey, Map.Entry::getValue,
			        (a, b) -> a, LinkedHashMap::new
			    ));
		

		result2 = sortedAsc.keySet().stream().reduce(1, (subtotal, element) -> subtotal * element);
		
		System.out.println("Result 2: " + result2);
	}
}
