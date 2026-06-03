package amazon_coding.slidingWindow;

public class SlidingWindowProblems {

	/*
	 * Given an integer array nums and an integer k, find the contiguous subarray of
	 * length k that has the maximum average value. Return the maximum average.
	 */

	public static double maxSubArrayAvg(int[] nums, int k) {

		if (k < 1 && nums.length < k) {
			throw new IllegalArgumentException("Not enough elements or target is less than 1");
		}

		double current_sum = 0;

		for (int i = 0; i < k; i++) {
			current_sum += nums[i];
		}
		double maxSum = current_sum;
		for (int i = k; i < nums.length; i++) {
			current_sum += nums[i] - nums[i - k];

			maxSum = Math.max(maxSum, current_sum);

		}
		return maxSum / k;

	}

	public static void main(String[] args) {
		System.out.println(maxSubArrayAvg(new int[] { 1, 12, -5, -6, 50, 3 }, 4));

		System.out.println(maxSubArrayAvg(new int[] { -1, -2, -3, -4 }, 2));
		System.out.println(maxSubArrayAvg(new int[] { 5 }, 1));

	}

}
