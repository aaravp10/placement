package com.srm;

import java.util.Arrays;

public class ReverseSringDemo {

	public static void main(String[] args) {
		String orginal = "Welcome";
		char[] chars = orginal.toCharArray();
		System.out.println(Arrays.toString(chars));
		int left = 0, right = chars.length - 1;
		while (left < right) {
			char temp = chars[left];
			chars[left] = chars[right];
			chars[right] = temp;
			left++;
			right--;
		}
		System.out.println("Reversed :" + new String(chars));
	}

}
