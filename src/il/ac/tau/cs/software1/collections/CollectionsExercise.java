package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * For every character that appears as a key in at least one of the given maps, counts the
	 * largest number of maps that map that character to one and the same string.
	 *
	 * For example, if 'a' is mapped to a set that holds "kk" in two of the maps, and every
	 * other string appears next to 'a' in only one map, then 'a' is mapped to 2.
	 *
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// For each character, how many of the maps map it to each string:
		// counts.get('a').get("kk") is the number of maps in which 'a' is mapped to "kk"
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> map : mapsList) {
			for (Character key : map.keySet()) {
				Map<String, Integer> countsOfKey = counts.get(key);
				if (countsOfKey == null) {
					countsOfKey = new HashMap<>();
					counts.put(key, countsOfKey);
				}
				// A set holds every string at most once, so each map adds at most 1 per string
				for (String string : map.get(key)) {
					Integer soFar = countsOfKey.get(string);
					countsOfKey.put(string, soFar == null ? 1 : soFar + 1);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Character key : counts.keySet()) {
			int best = 0;
			for (Integer count : counts.get(key).values()) {
				if (count > best) {
					best = count;
				}
			}
			result.put(key, best);
		}
		return result;
	}

	/*
	 * Returns a new list with the numbers of the given list, ordered by the cosine of their
	 * remainder modulo p, from the smallest cosine to the largest. Numbers whose remainders
	 * have the same cosine keep the order they had in the given list.
	 *
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// A copy, so that the given list is not touched (it may even be unmodifiable)
		List<Integer> sorted = new ArrayList<>(lst);
		// Collections.sort is stable, which is what keeps equal elements in their original order
		Collections.sort(sorted, new Comparator<Integer>() {

			@Override
			public int compare(Integer first, Integer second) {
				return Double.compare(Math.cos(first % p), Math.cos(second % p));
			}
		});
		return sorted;
	}
}
