package com.srm;

import java.util.Arrays;

public class AnagramCheckDemo {

	public static void main(String[] args) {
		String s1 = "listen";
		String s2 = "silent";
		
		char[] arr1 = s1.toLowerCase().toCharArray();
		char[] arr2 = s2.toLowerCase().toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		boolean isAnagrams = Arrays.equals(arr1, arr2);
		System.out.println(s1 +" and " + s2 +(isAnagrams? "are anagrams" : "are not anagrams"));
		
	}

}
