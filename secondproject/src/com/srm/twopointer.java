package com.srm;

public class twopointer {

	public static void main(String[] args) {
		int[] arr = { 1,2,2,2,3,4};
		int slow = 0;
		for (int fast = 1;fast < arr.length;fast++) {
			if(arr[slow] != arr[fast]) {
				slow++;
				arr[slow] = arr[fast];
			}
		}
		for (int i = 0; i<= slow; i++) {
			System.out.println(arr[i]+" " );
		}

	}

}
