package amazon_coding.complementSearch;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

	public static boolean isUnique(int []nums) {
		if (nums == null || nums.length < 2) {
			//throw new IllegalArgumentException("nums must have sufficient element");
			return true;
		}
		Set<Integer> unique=new HashSet<Integer>();
		
		for(int i=0;i<nums.length;i++) {
			
			if(!(unique.add(nums[i]))) {
				return false;
			}
		}
		
		return true;
	}
	public static boolean containsDuplicate(int []nums) {
		if (nums == null || nums.length < 2) {
		//	throw new IllegalArgumentException("nums must have sufficient element");
			return false;
		}
		Set<Integer> unique=new HashSet<Integer>();
		for(int i=0;i<nums.length;i++) {
			
			if(!unique.add(nums[i])) {
				return true;
			}
		}
		
		return false;
	}
	//
	public static void main(String[] args) {
		//System.out.println(isUnique(new int [] {1,2,3,4}));
		//System.out.println(containsDuplicate(new int [] {1,2,3,4}));
		
		System.out.println(isUnique(new int [] {-1,-2,-3,-1}));
		System.out.println(containsDuplicate(new int [] {-1,-2,-3,-1}));
		System.out.println(containsDuplicate(new int [] {-1}));


	}

}
