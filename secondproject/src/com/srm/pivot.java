package com.srm;

public class pivot {
	public static void main(String[] args) {
		int [] arr =  {7,3,4,6}; 
		long total = 0;
		long leftSum = 0;
		for(int value : arr) {
			total = total + value;
		}
		int pivot = -1;
		for(int i = 0; i < arr.length;i++) {
			long rightSum = total - leftSum - arr[1];
			if(leftSum == rightSum) {
				pivot = i;
				break;
			}
			leftSum = leftSum + arr[i];
		}
		System.out.println("Pivot Index " + pivot);
	}
}
