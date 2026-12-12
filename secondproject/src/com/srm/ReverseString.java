package com.srm;

import java.util.Arrays;

public class ReverseString {
		public static String reverse(String str) {
			char[] chars = str.toCharArray();
			int left = 0;
			int right = chars.length - 1;
			
			while( left < right ) {
				char temp = chars[left];
				chars[left] = chars[right];
				chars[right] = temp;
				left++;
				right--;
			}
			return new String(chars);
		}
	
	
	public static void main(String[] args) {
		String[] sarr = {"girl", "boy", "kid"};
		
		int left = 0, right = sarr.length - 1;
		while (left < right) {
			String temp = sarr[left];
			sarr[left] = sarr[right];
			sarr[right] = temp;
			left++;
			right--;

	}
		for(int x = 0; x < sarr.length; x++) {
			sarr[x] = reverse(sarr[x]);
		}
		
		2
		System.out.println(Arrays.toString(sarr));
}
}