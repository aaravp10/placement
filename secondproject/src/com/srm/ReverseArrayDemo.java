package com.srm;

public class ReverseArrayDemo {

	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		int left = 0, right = arr.length - 1;

		System.out.println(arr.length);
		System.out.println(arr.length - 1);
		while (left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
		System.out.println("Reversed array:");
		for (int v : arr)
			System.out.println(v + " ");
	}

}
