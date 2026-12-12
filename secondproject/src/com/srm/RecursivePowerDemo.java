package com.srm;

public class RecursivePowerDemo {
	static long power(int base, int exponent) {
		if (exponent == 0)
			return 1;
		return base *power(base, exponent -1);
	}
	public static void main(String[] args) {
		System.out.println("2^10 = " + power(2,10));
		System.out.println("5^3 = " + power(5,3));

	}

}
