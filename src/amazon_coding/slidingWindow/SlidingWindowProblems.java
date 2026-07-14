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

	
	
	/*
	 * You are entering a competition, and are given two positive integers
	 * initialEnergy and initialExperience denoting your initial energy and initial
	 * experience respectively.
	 * 
	 * You are also given two 0-indexed integer arrays energy and experience, both
	 * of length n.
	 * 
	 * You will face n opponents in order. The energy and experience of the ith
	 * opponent is denoted by energy[i] and experience[i] respectively. When you
	 * face an opponent, you need to have both strictly greater experience and
	 * energy to defeat them and move to the next opponent if available.
	 * 
	 * Defeating the ith opponent increases your experience by experience[i], but
	 * decreases your energy by energy[i].
	 * 
	 * Before starting the competition, you can train for some number of hours.
	 * After each hour of training, you can either choose to increase your initial
	 * experience by one, or increase your initial energy by one.
	 * 
	 * Return the minimum number of training hours required to defeat all n
	 * opponents.
	 * 
	 */

	public static int minNumberOfHours(int initialEnergy, int initialExperience, int[] energy, int[] experience) {
		int trainingHour = 0;
		int totalEnergy = 0;
		for (int en : energy) {
			totalEnergy += en;
		}

		trainingHour = totalEnergy - initialEnergy + 1;
		int currentExp = initialExperience;
		for (int i = 0; i < experience.length; i++) {

			if (currentExp <= experience[i]) {
				int need = experience[i] + 1 - currentExp;

				trainingHour += need;

				currentExp += need;
			}
			currentExp += experience[i];
		}
		return trainingHour;

	}

	/*
	 * private static int sum(int[] arr) { return Arrays.stream(arr).sum(); }
	 */

	public static int getWinner(int[] arr, int k) {
	int champ=arr[0];
	int wins=0;
	if(k>=arr.length-1) {
		int max =0;
		for(int i=1;i<arr.length;i++) {
			max=Math.max(max, arr[i]);
		}
		return max;
	}
	
	for(int i=1;i<arr.length && wins<k;i++) {
		
		if(champ>arr[i]) {
			wins++;
		}
		
		else {
			champ=arr[i];
			wins=1;
		}
	}
	
	return champ;

	}

	public static int[] searchRange(int[] nums, int target) {
		int first = findFirst(nums, target);
		int last = findLast(nums, target);

		return new int[] { first, last };

	}

	private static int findFirst(int[] nums, int target) {

		int ans = -1;
		int left = 0;
		int right = nums.length - 1;

		while (left <= right) {
			int mid = left + (right - left) / 2;
			System.out.println(nums[mid]);
			if (nums[mid] == target) {
				ans = mid;
				right = mid - 1;
			} else if (nums[mid] < target) {
				left = mid + 1;

			} else {
				right = mid - 1;
			}
			System.out.println(ans);
		}

		return ans;

	}

	private static int findLast(int[] nums, int target) {
		int ans = -1;
		int left = 0;
		int right = nums.length - 1;
		while (left <= right) {
			int mid = left + (right - left) / 2;
			if (nums[mid] == target) {
				ans = mid;
				left = mid + 1;
			} else if (nums[mid] < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return ans;
	}

	public static char nextGreatestLetter(char[] letters, char target) {

		char result = letters[0];

		int left = 0;
		int right = letters.length - 1;
		while (left <= right) {
			int mid = left + (right - left) / 2;
			if (letters[mid] > target) {
				result = letters[mid];
				right = mid - 1;
			} else {
				left = mid + 1;
			}

		}

		return result;

	}

	public static void main(String[] args) {
		//System.out.println(maxSubArrayAvg(new int[] { 1, 12, -5, -6, 50, 3 }, 4));

		//System.out.println(maxSubArrayAvg(new int[] { -1, -2, -3, -4 }, 2));
		//System.out.println(maxSubArrayAvg(new int[] { 5 }, 1));
		System.out.println(getWinner(new int[] {2,1,3,5,4,6,7}, 2));

	}

}
