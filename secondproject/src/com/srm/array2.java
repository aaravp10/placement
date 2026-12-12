package com.srm;
import java.util.Arrays;
public class array2 {
	public static void main(String[] args) {
		int[] sales = {100,200,300,400,500};
		int n = sales.length;
		long[] suffix = new long[n];
		suffix[n - 1] = sales[n - 1];
		for (int i = n - 2;i>=0;i--) {
			suffix[i] = suffix[i + 1] + sales[1];
		}
		System.out.println(Arrays3.toString(suffix));
	}
}
