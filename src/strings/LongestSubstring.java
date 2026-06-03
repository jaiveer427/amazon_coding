package strings;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {

	public static int lengthOfLongestSubstring(String s) {
		if (s.isEmpty()) {
			return 0;
		}
		if (s.isBlank()) {
			return 1;
		}
		int left = 0;
		int start = 0;
		int maxLength = 0;
		Set<Character> seen = new HashSet<>();
		for (int right = 0; right < s.length(); right++) {

			while (seen.contains(s.charAt(right))) {
				seen.remove(s.charAt(left));
				left++;
			}
			seen.add(s.charAt(right));
			if (right - left + 1 > maxLength) {
				maxLength = right - left + 1;
				start = left;
			}

		}

		return maxLength;

	}

	public static String longestUniqueSubstring(String s) {
		if (s.isEmpty()) {
			return s;
		}
		if (s.isBlank()) {
			return s;
		}
		int left = 0;
		int start = 0;
		int maxLength = 0;
		Set<Character> seen = new HashSet<>();
		for (int right = 0; right < s.length(); right++) {

			while (seen.contains(s.charAt(right))) {
				seen.remove(s.charAt(left));
				left++;
			}
			seen.add(s.charAt(right));
			if (right - left + 1 > maxLength) {
				maxLength = right - left + 1;
				start = left;
			}

		}

		return s.substring(start, (start + maxLength));

	}
	/*
	 * Given two strings needle and haystack, return the index of the first
	 * occurrence of needle in haystack, or -1 if needle is not part of haystack.
	 */

	public static int strStr(String haystack, String needle) {
		if (needle.isEmpty()) {
			return 0;
		}
		int m = haystack.length();
		int n = needle.length();

		for (int i = 0; i <= m-n; i++) {
			int j = 0;
			while (j < n) {
            char nChar = needle.charAt(j);
			char hChar = haystack.charAt(i + j);
            if(hChar!=nChar){
                break;
            }
				j++;
			}
			if (j == n) {
				return i;
			}
		}

		return -1;

	}

	public static void main(String[] args) {

		//System.out.println(lengthOfLongestSubstring("abcabcbb"));
		//System.out.println(longestUniqueSubstring("abcabcbb"));
		// Input: haystack = "sadbutsad", needle = "sad"
		// Output: 0
		System.out.println(strStr("leetcode", "leeto"));

	}

}
