package com.srm;

public class MaxMinArray {
	public static void main(String[]args) {
		int[] values = {45, 12, 89, 3, 67};
		int max = values[0], min = values[0];
		for(int v : values) {
			if(v > max)
				max = v ;
			if (v < min)
				min = v;
		}
		System.out.println("Max = "+ max);
		System.out.println("Min = "+ min);
	}
	

}
