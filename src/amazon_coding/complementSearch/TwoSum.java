package amazon_coding.complementSearch;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	/*
	 * Given an array of integers nums and an integer target, return the indices of
	 * the two numbers such that they add up to target.
	 */

	public static int[] twoSum(int[] nums, int target) {

		if (nums == null || nums.length < 2) {
			throw new IllegalArgumentException("nums must have atleast two element");
		}
		Map<Long, Integer> lastSeen = new HashMap<Long, Integer>();

		for (int i = 0; i < nums.length; i++) {
			// int complement = target - nums[i];
			long complement = (long) target - nums[i];

			if (lastSeen.containsKey(complement)) {
				return new int[] { lastSeen.get(complement), i };
			}
			lastSeen.put((long) nums[i], i);
		}

		return new int[] {};
	}

	public static void main(String[] args) {

		// System.out.println(Arrays.toString(twoSum(new int[] { 2, 7, 11, 15 }, 9)));

		// System.out.println(Arrays.toString(twoSum(new int[] { 3, 2, 4 }, 6)));

		System.out.println(Arrays.toString(twoSum(new int[] { -1, -2, -3, -4, -5 }, -8)));

		// System.out.println(Arrays.toString(twoSum(new int[] { 2, 7, 11, 15 }, 10)));

		// System.out.println(Arrays.toString(twoSum(new int[] {1000000000,3,7,999999997
		// }, 2000000000)));
		System.out.println(Arrays.toString(twoSum(new int[] { 1, 2, 3, 4, 10 }, 14)));

		// System.out.println(Arrays.toString(twoSum(new int[] {}, 9)));

	}

}
