package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character, Integer> result = new HashMap<>();
		ArrayList<Character> keys = new ArrayList<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character key : map.keySet()) {
				if (!keys.contains(key)) {
					keys.add(key);
				}
			}
		}
		for (Character key : keys) {
			Map<Set<String>, Integer> countMap = new HashMap<>();
			for (Map<Character, Set<String>> map : mapsList) {
				if (map.containsKey(key)) {
					Set<String> valueSet = map.get(key);
					if(!valueSet.isEmpty()) {
						if (countMap.containsKey(valueSet)) {
							countMap.put(valueSet, countMap.get(valueSet) + 1);
						} else {
							countMap.put(valueSet, 1);
						}
					} else {
						countMap.put(valueSet, 0);
					}
					
				}
			}
			int maxCount = 0;
			for (Set<String> valueSet : countMap.keySet()) {
				int count = countMap.get(valueSet);
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(key, maxCount);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> result = new ArrayList<>();
		for(Integer num : lst) {
			result.add(num);
		}
		Collections.sort(result, (a, b) -> {
			int modA = a % p;
			int modB = b % p;
			if (Math.cos(modA) < Math.cos(modB)) {
				return -1;
			} else if (Math.cos(modA) > Math.cos(modB)) {
				return 1;
			} else {
				return 0;
			}
		});
		return result;
	}
}
