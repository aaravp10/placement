package com.srm;


public class cal {
	public static void main(String[] args) {
		int[] sales = {100,200,300,400};
		for(int i = 0;i < sales.length;i++) {
			for(int j = i; j < sales.length;i++) {
				for(int k = i;k <= j; k++){
					System.out.println(sales[k]+" ");
				}
				System.out.println();
			}
			
		}

	}

}