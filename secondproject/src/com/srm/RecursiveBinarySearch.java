package com.srm;


	import java.util.Arrays;

	public class RecursiveBinarySearch {

	    
	    public static int binarySearch(int[] arr, int low, int high, int target) {
 	        if (low <= high) {
	            int mid = low + (high - low) / 2;

	            if (arr[mid] == target) {
	                return mid;
	            }

	            
	            if (arr[mid] > target) {
	                return binarySearch(arr, low, mid - 1, target);
	            }

	            return binarySearch(arr, mid + 1, high, target);
	        }

	        return -1;
	    }

	    public static void main(String[] args) {
	        int[] arr = {2, 4, 6, 8, 10, 12, 14, 16};
	        int target = 10;

	        Arrays.sort(arr);

	        int result = binarySearch(arr, 0, arr.length - 1, target);

	        if (result == -1) {
	            System.out.println("Element " + target + " is not present in the array.");
	        } else {
	            System.out.println("Element " + target + " found at index " + result + ".");
	        }
	    }
	}
	