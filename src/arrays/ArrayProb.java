package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class ArrayProb {

	public static int largetElement(int[] nums) {
		int max = nums[0];
		for (int num : nums) {

			if (num > max) {
				max = num;
			}
		}

		return max;
	}

	public static int largestElementIndex(int[] nums) {
		int index = -1;
		int max = nums[0];

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > max) {
				max = nums[i];
				index = i;
			}
		}

		return index;

	}

	// bubble sort O(N2)
	public static void sortArr(int[] nums) {
		int len = nums.length;
		for (int i = 0; i < len; i++) {
			for (int j = 0; j < len - i - 1; j++) {
				if (nums[j] > nums[j + 1]) {
					int temp = nums[j];
					nums[j] = nums[j + 1];
					nums[j + 1] = temp;
				}
			}

		}

	}

	public static void rotateLeft(int d, List<Integer> arr) {
		int len = arr.size();
		d = d % len;
		reverse(arr, 0, d - 1);
		reverse(arr, d, len - 1);
		reverse(arr, 0, len - 1);

	}

	private static void reverse(List<Integer> list, int start, int end) {
		while (start < end) {
			Integer temp = list.get(start);
			list.set(start, list.get(end));
			list.set(end, temp);
			start++;
			end--;
		}

	}

	private static void reverseArray(List<Integer> list) {
		int start = 0;
		int end = list.size() - 1;
		while (start < end) {
			Integer temp = list.get(start);
			list.set(start, list.get(end));
			list.set(end, temp);
			start++;
			end--;
		}

	}

	public static int removeElement(int[] nums, int val) {
		int count = 1;
		int start = 0;
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] != val) {

				nums[start] = nums[i];
				start++;

			}

		}

		System.out.println(Arrays.toString(nums));

		return start;

	}

	public static int searchInsert(int[] nums, int target) {
		int low = 0;
		int high = nums.length - 1;
		while (low <= high) {
			int mid = low + (high - low) / 2;
			if (nums[mid] == target) {
				return mid;
			} else if (nums[mid] < target) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}
		return low;
	}

	public static int lengthOfLastWord(String s) {
		int length = 0;
		int i = s.length() - 1;
		while (i >= 0 && s.charAt(i) == ' ') {
			i--;
		}
		while (i >= 0 && s.charAt(i) != ' ') {
			length++;
			i--;
		}
		return length;

	}

	public static int minPasses(int[] shelf) {

		Objects.requireNonNull(shelf, "shelf cannot be null");
		int len = shelf.length;
		int[] pos = new int[len + 1];

		for (int i = 0; i < len; i++) {
			System.out.println(shelf[i]);
			pos[shelf[i]] = i;

		}
		//System.out.println(Arrays.toString(pos));
		//System.out.println(Arrays.toString(shelf));
		int passes = 1;
		for (int i = 1; i < len; i++) {
			if (pos[i + 1] < pos[i]) {
				passes++;
			}

		}
		return passes;

	}

	public static void main(String[] args) {
		// System.out.println(largetElement(new int[] { 1, 2, 3, 6, 5, 7, 8, 10 }));
		// System.out.println(largestElementIndex(new int[] { 1, 2, 3, 6, 5, 7, 8, 10
		// }));

		// int[] arr = new int[] { 1, 2, 3, 6, 5, 7, 8, 10, 4 };
		// sortArr(arr);
		// System.out.println(Arrays.toString(arr));
		// System.out.println();

		// List<Integer> arr1 = Arrays.asList(1, 2, 3, 4, 5);
		// rotateLeft(2, arr1);
		// System.out.println(arr1);

		// int[] nums = { 0, 1, 2, 2, 3, 0, 4, 2 };
		// int val = 2;
		// System.out.println(removeElement(nums, val));

		int[] shelf = null;

		System.out.println(minPasses(shelf));

	}

}
