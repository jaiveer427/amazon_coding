package amazon_coding.complementSearch;

import java.util.HashSet;
import java.util.Set;

public class HappyNumber {

	/*
	 * 
	 * 3. Happy Number Problem Statement
	 * 
	 * Write an algorithm to determine if a number n is happy.
	 * 
	 * A happy number is defined by the following process:
	 * 
	 * Replace the number by the sum of the squares of its digits. Repeat the
	 * process until: the number equals 1, OR it loops endlessly in a cycle.
	 * 
	 * Return true if n is a happy number, otherwise return false.
	 */

	public static boolean isHappyNumber(int num) {
		Set<Integer> seen = new HashSet<>();
		while (num != 1 && !seen.contains(num)) {

			seen.add(num);
			num = getNextNumber(num);
			System.out.println(num);

		}

		return num == 1;
	}

	public static int getNextNumber(int n) {
		int temp = n;
		int sum = 0;
		while (temp > 0) {
			int digit = temp % 10;
			sum += digit * digit;
			temp = temp / 10;

		}
		return sum;
	}

	// Floyd Cycle Detection

	public static boolean isHappyNumberUsingFloyed(int num) {
		int slow = num;
		int fast = num;
		
		do {
			slow = getNextNumber(slow);
	
			fast = getNextNumber(getNextNumber(fast));
		} while (slow != fast);

		return slow == 1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(isHappyNumber(19));
		System.out.println(isHappyNumberUsingFloyed(2));

	}

}
