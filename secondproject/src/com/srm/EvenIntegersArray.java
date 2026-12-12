package com.srm;

	import java.util.Arrays;

	public class EvenIntegersArray {
	    public static void main(String[] args) {
	        int[] arr = {3, 2, 5, 4, 9, 8, 6};

	        
	        int count = 0;
	        for (int num : arr) {
	            if (num % 2 == 0) {
	                count++;
	            }
	        }

	        
	        int[] evenArr = new int[count];
	        int index = 0;

	        
	        for (int num : arr) {
	            if (num % 2 == 0) {
	                evenArr[index++] = num;
	            }
	        }

	       
	        System.out.println("Number of even integers: " + count);
	        System.out.println("New Array with even integers: " + Arrays.toString(evenArr));
	    }
	}

