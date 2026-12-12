package com.srm;

import java.util.Arrays;

public class Animals {

	public static void main(String[] args) {
		String[] arr = { "dog", "cat", "lion", "sheep" };

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != null && !arr[i].isEmpty()) {

				arr[i] = arr[i].substring(0, 1).toUpperCase() + arr[i].substring(1);
			}
		}

		 System.out.println("Modified Array: " + Arrays.toString(arr));
	}
}
