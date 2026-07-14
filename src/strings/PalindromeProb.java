package strings;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class PalindromeProb {

	public static int longestPalindromeLength(String s) {
		if (s.isEmpty()) {
			return 0;
		}
		if (s.isBlank()) {
			return 1;
		}
		int length = 0;
		boolean hasOdd = false;
		int[] counts = new int[128];
		for (char c : s.toCharArray()) {
			counts[c]++;
		}
		for (int count : counts) {
			length += (count / 2) * 2;
			if (count % 2 != 0) {
				hasOdd = true;
			}

		}

		return hasOdd ? length + 1 : length;

	}

	public static int romanToInt(String s) {

		Map<Character, Integer> romanValues = Map.of('I', 1, 'V', 5, 'X', 10, 'L', 50, 'C', 100, 'D', 500, 'M', 1000);
		int len = s.length();

		int result = 0;

		for (int i = 0; i < len; i++) {

			int currentValue = romanValues.get(s.charAt(i));
			if (i < len - 1 && currentValue < romanValues.get(s.charAt(i + 1))) {
				result -= currentValue;

			} else {
				result += currentValue;
			}

		}

		return result;
	}

	public static String longestCommonPrefix(String[] strs) {
		if (strs == null || strs.length == 0) {
			return "";
		}

		String prefix = strs[0];

		for (int i = 1; i < strs.length; i++) {

			if (strs[i] == null || strs[i].isEmpty()) {
				return "";
			}
			while (strs[i].indexOf(prefix) != 0) {
				prefix = prefix.substring(0, prefix.length() - 1);

				if (prefix.isEmpty()) {
					return "";
				}

			}

		}

		return prefix;

	}

	/*
	 * 
	 * Given a string s containing just the characters '(', ')', '{', '}', '[' and
	 * ']', determine if the input string is valid.
	 * 
	 * An input string is valid if:
	 * 
	 * Open brackets must be closed by the same type of brackets. Open brackets must
	 * be closed in the correct order. Every close bracket has a corresponding open
	 * bracket of the same type.
	 */

	public static boolean isValid(String s) {
		if (s.length() % 2 != 0) {
			return false;
		}

		// Stack<Character> container = new Stack<Character>();
		ArrayDeque<Character> container = new ArrayDeque<>();
		for (int i = 0; i < s.length(); i++) {
			char current = s.charAt(i);
			if (current == '(') {
				container.push(')');

			} else if (current == '{') {
				container.push('}');

			} else if (current == '[') {

				container.push(']');
			} else {
				if (container.isEmpty() || container.pop() != current) {
					return false;
				}
			}

		}
		return container.isEmpty();

	}

	public static boolean isValidUsingCharArr(String s) {
		char[] stack = new char[s.length()];
		int head = 0;
		for (char c : s.toCharArray()) {
			switch (c) {
			case '(':
				stack[head++] = ')';
				break;
			case '[':
				stack[head++] = ']';
				break;
			case '{':
				stack[head++] = '}';
				break;
			default:
				if (head == 0 || stack[--head] != c)
					return false;
			}
		}
		return head == 0;
	}
	// babad

	public static String longestPalindrome(String s) {
		if (s == null || s.length() < 1)
			return "";

		int start = 0, end = 0;
		for (int i = 0; i < s.length(); i++) {
			int len1 = expandAroundCenter(s, i, i); // Odd
			int len2 = expandAroundCenter(s, i, i + 1);// even
			int len = Math.max(len1, len2);

			if (len > end - start) {
				start = i - (len - 1) / 2;
				end = i + len / 2;
			}

		}

		return s.substring(start, end + 1);

	}

	private static int expandAroundCenter(String s, int left, int right) {

		while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
			left--;
			right++;
		}

		return right - left - 1;
	}

	public static void main(String[] args) {
		// System.out.println(longestPalindrome("abccccdd")); // dccaccd

		// System.out.println(romanToInt("III"));

		// System.out.println(longestCommonPrefix(new String[] { "ab", "a" }));
		// String input = "(])[";
		// System.out.println(isValid(input));
		System.out.println(longestPalindrome("babad"));

	}

}
