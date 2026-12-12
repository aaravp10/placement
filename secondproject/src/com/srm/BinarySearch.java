package com.srm;

public class BinarySearch {

	public static void main(String[] args) {
		int[] arr = {2, 5, 8, 12, 14, 23, 38, 45};
		int target = 23;
		int low = 0, high = arr.length -1, foundIndex = -1;
		System.out.println(" Length " + (arr.length - 1));
		System.out.println(" mid Index" + low + (high - low)/2);
		
		while (low <= high) {
			int mid = low + (high - low )/ 2;
			if (arr[mid] == target) {
				foundIndex = mid;
				break;
			}else if (arr[mid] < target)
				low = mid + 1;
			else
				high = mid - 1;
		}
		System.out.println(foundIndex != -1 ? "Found at Index " + foundIndex : " not found");
	}

}
