package com.srm;



	
	import java.util.Arrays;
	public class circulararrat {
 
		public static void main(String[] args) {
			int[] arr = {10, 20, 30, 40, 50, 60, 70};
			int k = 2, n = arr.length;
			int[] res = new int[n];
			for (int i = 0; i < n; i++) res[(i + k) % n] = arr[i];
			System.out.println(Arrays.toString(res));
		}
	}

