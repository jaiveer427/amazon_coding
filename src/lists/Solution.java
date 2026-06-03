package lists;

class ListNode {
	int val;
	ListNode next;

	ListNode() {
	}

	ListNode(int val) {
		this.val = val;
	}

	ListNode(int val, ListNode next) {
		this.val = val;
		this.next = next;
	}
}

public class Solution {
	public static ListNode addTwoNumbersR(ListNode l1, ListNode l2) {
		return addNode(l1, l2, 0);

	}

	public static ListNode addNode(ListNode l1, ListNode l2, int carry) {
		if (l1 == null && l2 == null && carry == 0) {
			return null;
		}
		int sum = carry;
		if (l1 != null) {
			sum += l1.val;
			l1 = l1.next;
		}
		if (l2 != null) {
			sum += l2.val;
			l2 = l2.next;
		}

		ListNode result = new ListNode(sum % 10);
		result.next = (addNode(l1, l2, sum / 10));

		return result;

	}

	public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
		ListNode dummyHead = new ListNode(0);
		ListNode curr = dummyHead;
		int carry = 0;

		while (l1 != null || l2 != null || carry != 0) {
			int x = (l1 != null) ? l1.val : 0;
			int y = (l2 != null) ? l2.val : 0;

			int sum = carry + x + y;
			carry = sum / 10;
			curr.next = new ListNode(sum % 10);

			curr = curr.next;
			if (l1 != null)
				l1 = l1.next;
			if (l2 != null)
				l2 = l2.next;
		}
		return dummyHead.next;
	}

	public static boolean isPalindrome(int x) {
		int temp = x;
		int reverse = 0;
		while (temp > 0) {
			int digit = temp % 10;
			reverse = reverse * 10 + digit;
			temp = temp / 10;
		}
		return reverse == x;

	}

	public static void main(String[] args) {
		/*
		 * 
		 * Input: l1 = [2,4,3], l2 = [5,6,4] Output: [7,0,8] Explanation: 342 + 465 =
		 * 807.
		 */

		System.out.println(isPalindrome(-121));
	}

}