package com.srm;

public class Longdemo {

	public static void main(String[] args) {
		int n = 1000;
		int count = 0;
		
		for (int i = n; i > 1; i/=2) {
			count ++;
		}
		System.out.println(count);
	}

}
