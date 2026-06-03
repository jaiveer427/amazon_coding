package strings;

import java.util.Arrays;

public class PalindromeProb {
	

	

	public static void main(String[] args) {
	
		int [] counts=new int[128];
		
		String s="Hello";
		for(char c: s.toCharArray()) {
			counts[c]++;
		}
		
		System.out.println(Arrays.toString(counts));

	}

}
