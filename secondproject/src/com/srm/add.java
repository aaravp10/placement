package com.srm;

public class add {
	int a = 10;
	static int b = 10;
	void m1()
	{
		int b = 10;
		System.out.println("aaaa"+a);
		System.out.println("aaaa"+b);
	}

	public static void main(String[] args) {
		add srm = new add();
		srm.m1();
		System.out.println(add.b);
	}
}

