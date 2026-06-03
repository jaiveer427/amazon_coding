package amazon_coding.complementSearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ValidAnagram {

	public static boolean isValidAnagram(String s1, String s2) {

		if ((s1 == null || s2 == null) || (s1.length() != s2.length())) {
			return false;
		}

		Map<Character, Integer> freq = new HashMap<Character, Integer>();
		for (int i = 0; i < s1.length(); i++) {
			char key = s1.charAt(i);
			freq.put(key, freq.getOrDefault(key, 0) + 1);

		}
		for (int i = 0; i < s2.length(); i++) {
			char key = s2.charAt(i);
			freq.put(key, freq.getOrDefault(key, 0) - 1);
			if (freq.get(key) == 0) {
				freq.remove(key);
			}

		}

		return freq.isEmpty();
	}

	// ["eat","tea","tan","ate","nat","bat"]

	public static List<List<String>> groupAnagram(String[] words) {
		if (words == null || words.length == 0) {
			return new ArrayList<List<String>>();
		}
		Map<String, List<String>> group = new HashMap<String, List<String>>();
		for (String word : words) {
			char[] chars = word.toCharArray();
			Arrays.sort(chars);
			String key = new String(chars);
			group.putIfAbsent(key, new ArrayList<String>());
			group.get(key).add(word);

		}

		return new ArrayList<List<String>>(group.values());

	}

	public static List<List<String>> groupAnagramUsingStream(String[] words) {
		if (words == null || words.length == 0) {
			return new ArrayList<List<String>>();
		}

		Map<String, List<String>> group = Arrays.stream(words).collect(Collectors.groupingBy(word -> {
			char[] chars = word.toCharArray();
			Arrays.sort(chars);
			return new String(chars);

		}));
		System.out.println(group);

		return new ArrayList<List<String>>(group.values());
	}

	public static void main(String[] args) {
		// System.out.println(isValidAnagram("anagram", "nagaram"));
		// System.out.println(isValidAnagram("rat", "car"));

		// System.out.println(isValidAnagram("abc", "ab"));
		System.out.println(groupAnagram(new String[] { "eat", "tea", "tan", "ate", "nat", "bat" }));
		System.out.println(groupAnagramUsingStream(new String[] { "eat", "tea", "tan", "ate", "nat", "bat" }));
		System.out.println(groupAnagram(new String[] { "","","" }));
		System.out.println(groupAnagram(new String[] {"abc","bca","cab","bac"}));
	}

}
