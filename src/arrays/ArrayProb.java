package arrays;

import java.util.Arrays;
import java.util.List;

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
		int length=0;
		int i=s.length()-1;
		while(i>=0&& s.charAt(i)==' ') {
			i--;
		}
		while(i>=0&& s.charAt(i)!=' ') {
			length++;
			i--;
		}
		return length;
		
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

		String s = "Hello World bbccb  ";

		System.out.println(lengthOfLastWord(s));
	}

}
