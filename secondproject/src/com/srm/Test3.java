package com.srm;

public class Test3 {
	public static void main(String[] args) {
		String s1= new String("Hello");
		 String s2 =new String("Hello");
			if (s1==s2) {
				System.out.println("equals");
			} else {
				System.out.println("Not equals");
			}
			if (s1.equals(s2)) {
				System.out.println("Equal");
			} else {
				System.out.println("Not Equal");
			}
	}
}