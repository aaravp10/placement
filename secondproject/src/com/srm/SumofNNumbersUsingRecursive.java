package com.srm;

public class SumofNNumbersUsingRecursive {
	static long sumOfN(int n) {
		if (n==1)
			return 1;
		return sumOfN(n - 1)+n;
	}
	public static void main(String[] args) {
		long res = sumOfN(10);
		System.out.println(res);

	}

}
