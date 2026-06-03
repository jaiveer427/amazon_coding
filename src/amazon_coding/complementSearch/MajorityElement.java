package amazon_coding.complementSearch;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class MajorityElement {

	public static int majorityElement(int[] nums) {
		int len = nums.length / 2;

		System.out.println("Length :" + len);
		Map<Integer, Integer> freq = new HashMap<Integer, Integer>();
		for (int i = 0; i < nums.length; i++) {
			int key = nums[i];

			freq.put(key, freq.getOrDefault(key, 0) + 1);
			if (freq.get(key) > len) {

				return key;
			}

		}

		return 0;

	}

	// Boyer-Moore Voting Algorithm

	public static int majorityElementUsingBoyer(int[] nums) {
		int candidate = nums[0];
		int count = 0;

		for (int num : nums) {
			if (count == 0) {
				candidate = num;
			}
			count += (candidate == num) ? 1 : -1;
			System.out.println("count: "+ count);

		}
		return candidate;
	}

	public static void main(String[] args) {
	//	System.out.println(majorityElement(new int[] { 1 }));
		System.out.println(majorityElementUsingBoyer(new int [] {3,3,2}));

	}

}
