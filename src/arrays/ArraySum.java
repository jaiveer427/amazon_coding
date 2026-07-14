package arrays;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ArraySum {

	public static int[] twoSumUsingBruteForce(int[] arr, int target) {
		if (arr == null || arr.length < 2) {
			throw new IllegalArgumentException("Array must have two elements");
		}

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length - 1; j++) {
				int sum = arr[i] + arr[j];
				if (sum == target) {
					return new int[] { i, j };
				}
			}
		}

		throw new IllegalArgumentException("Not able to find the required pair");
	}

	// two sum using two pointer for sorted array

	public static int[] twoSumUsingTwoPointer(int[] arr, int target) {
		if (arr == null || arr.length < 2) {
			throw new IllegalArgumentException("Array must have two elements");
		}
		Arrays.sort(arr);
		int left = 0;
		int right = arr.length - 1;
		while (left < right) {
			int sum = arr[left] + arr[right];
			if (sum == target) {
				return new int[] { left, right };
			} else if (sum < target) {
				left++;
			} else {
				right--;
			}

		}

		throw new IllegalArgumentException("Not able to find the required pair");
	}

	// two sum using hashmap and complement

	public static int[] twoSumUsingHashMap(int[] arr, int target) {
		if (arr == null || arr.length < 2) {
			throw new IllegalArgumentException("Array must have two elements");
		}
		Map<Integer, Integer> pairs = new HashMap<Integer, Integer>();

		for (int i = 0; i < arr.length; i++) {
			int complement = target - arr[i];
			if (pairs.containsKey(complement)) {
				return new int[] { pairs.get(complement), i };
			}
			pairs.put(arr[i], i);
		}

		throw new IllegalArgumentException("Not able to find the required pair");
	}

	public static int containerWithMaxArea(int[] arr) {
		if (arr == null || arr.length < 1) {
			throw new IllegalArgumentException("Array must not be empty");
		}
		int left = 0;
		int right = arr.length - 1;
		int maxArea = 0;
		while (left < right) {
			int height = Math.min(arr[left], arr[right]);
			int width = right - left;
			int area = height * width;
			maxArea = Math.max(area, maxArea);

			if (arr[left] < arr[right]) {
				left++;
			} else {
				right--;
			}

		}

		return maxArea;
	}

	public static int maxProfit(int[] prices) {
		if (prices == null || prices.length == 0) {
			return 0;
		}

		int maxProfit = 0;
		int minPrice = Integer.MAX_VALUE;
		for (int currentPrice : prices) {
			minPrice = Math.min(currentPrice, minPrice);
			maxProfit = Math.max(maxProfit, currentPrice - minPrice);

			/*
			 * if (currentPrice < minPrice) { minPrice = currentPrice;
			 * 
			 * } else if (currentPrice - minPrice > maxProfit) { maxProfit = currentPrice -
			 * minPrice;
			 * 
			 * }
			 */
		}

		return maxProfit;
	}

	// 3Sum
	/*
	 * Given an integer array nums, return all the triplets [nums[i], nums[j],
	 * nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] +
	 * nums[k] == 0.
	 * 
	 * Notice that the solution set must not contain duplicate triplets.
	 */

	public static List<List<Integer>> threeSum(int[] nums) {
		List<List<Integer>> result = new ArrayList<List<Integer>>();

		if (nums == null || nums.length < 3) {
			return result;
		}

		Arrays.sort(nums);
		int n = nums.length;

		for (int i = 0; i < n - 2; i++) {

			if (nums[i] > 0) {
				break;
			}
			if (i > 0 && nums[i] == nums[i - 1]) {
				continue;

			}

			int left = i + 1;
			int right = n - 1;
			int target = -nums[i];

			while (left < right) {
				int currentSum = nums[left] + nums[right];
				if (currentSum == target) {
					result.add(Arrays.asList(nums[i], nums[left], nums[right]));

					while (left < right && nums[left] == nums[left + 1]) {
						left++;
					}
					while (left < right && nums[right] == nums[right - 1]) {

						right--;
					}
					left++;
					right--;
				}

				else if (currentSum < target) {
					left++;
				} else {
					right--;
				}

			}

		}

		return result;

	}

	public static List<List<Integer>> fourSum(int[] nums, int target) {
		 List<List<Integer>> result = new ArrayList<List<Integer>>();

	        if (nums == null || nums.length < 4) {
	            return result;
	        }

	        Arrays.sort(nums);
	        int n = nums.length;

	        for (int i = 0; i < n - 3; i++) {

	            if (i > 0 && nums[i] == nums[i - 1]) {
	                continue;
	            }

	            for (int j = i + 1; j < n - 2; j++) {
	                if (j > i + 1 && nums[j] == nums[j - 1]) {
	                    continue;

	                }

	                int left = j + 1;
	                int right = n - 1;

	                while (left < right) {
	                	//System.out.println("left: " + left + " right :"+ right);
	                    long currentSum = (long) nums[i] + nums[j] + nums[left] + nums[right];

	                    if (currentSum == target) {
	                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
	                        while (left < right && nums[left] == nums[left +1]) {
	                            left++;
	                        }
	                        while (left < right && nums[right] == nums[right - 1]) {
	                            right--;
	                        }
	                        left++;
	                        right--;

	                    } else if (currentSum < target) {
	                        left++;
	                    } else {
	                        right--;
	                    }

	                }

	            }

	        }
	        return result;

	}

	// count element frequency in array

	public static Map<Integer, Integer> elementFreqInArr(int[] arr) {
		Map<Integer, Integer> freq = new HashMap<Integer, Integer>();

		if (arr == null || arr.length < 1) {
			return freq;
		}

		for (int i = 0; i < arr.length; i++) {

			if (!freq.containsKey(arr[i])) {
				int count = 1;
				for (int j = i + 1; j < arr.length; j++) {
					if (arr[i] == arr[j]) {
						count++;
					}
				}
				freq.put(arr[i], count);
			}

		}

		return freq;
	}

	// Optimized

	public static Map<Integer, Integer> elementFreqInArrOptimized(int[] arr) {
		Map<Integer, Integer> freq = new HashMap<Integer, Integer>();

		if (arr == null || arr.length < 1) {
			return freq;
		}

		for (int num : arr) {
			freq.put(num, freq.getOrDefault(num, 0) + 1);

		}

		return freq;
	}

	/*
	 * Given two sorted arrays nums1 and nums2 of size m and n respectively, return
	 * the median of the two sorted arrays.
	 * 
	 * The overall run time complexity should be O(log (m+n)).
	 */

	public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
		double median = 0.0;
		// int[] merged = merge(nums1, nums2);
		if (nums1 == null || nums2 == null) {
			throw new IllegalArgumentException("Input arrays cannot be null.");
		}
		if (nums1.length > nums2.length) {
			return findMedianSortedArrays(nums2, nums1);
		}

		int m = nums1.length; // 3
		int n = nums2.length; // 4
		int low = 0;
		int high = m; // 3
		int midLen = (m + n + 1) / 2; // 3+4+1=8/2=4

		while (low <= high) {

			int partitionX = low + (high - low) / 2; // 1
			int partitionY = midLen - partitionX; // 4-1=3

		}
		return median;

	}

	public static int[] merge(int[] nums1, int[] nums2) {
		int n = nums1.length;
		int m = nums2.length;

		int[] merged = new int[n + m];

		int i = 0, j = 0, k = 0;

		while (i < n && j < m) {

			if (nums1[i] <= nums2[j]) {
				merged[k++] = nums1[i++];

			} else {
				merged[k++] = nums2[j++];

			}
		}

		while (i < n) {
			merged[k++] = nums1[i++];
		}
		while (j < m) {
			merged[k++] = nums2[j++];
		}

		return merged;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Instant start = Instant.now();
		// System.out.println(Arrays.toString(twoSumUsingBruteForce(new
		// int[]{2,7,11,15}, 9)));
		// System.out.println(Arrays.toString(twoSumUsingHashMap(new int[] { 3, 3 },
		// 6)));
		// Instant end = Instant.now();
		// Duration duration = Duration.between(start, end);
		// System.out.println(duration.toMillis());

		// System.out.println(containerWithMaxArea(new int[] { 1, 8, 6, 2, 5, 4, 8, 3, 7
		// }));
		// System.out.println(containerWithMaxArea(new int[] { 1, 2, 3, 4, 5 }));

		// System.out.println(maxProfit(new int[] { 7, 6, 4, 3, 1 }));
		// System.out.println(elementFreqInArrOptimized(new int[] { 1, 1, 1, 2, 2 }));

		int[] nums = { 1000000000,1000000000,1000000000,1000000000};
		int[] nums1 = { 1, 3, 8 };
		int[] nums2 = { 2, 7, 10, 11 };
		// System.out.println(findMedianSortedArrays(nums1, nums2));
		//System.out.println(threeSum(nums));
		System.out.println(fourSum(nums, 0));
	}

}
