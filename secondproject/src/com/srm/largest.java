package com.srm;

import java.util.Scanner;
 
public class largest{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter three numbers");
	int a = sc.nextInt(),b = sc.nextInt(), c = sc.nextInt();	
		
	if (a >= b){
		
		System.out.printf("the largest :" + a );
		if (a >= c)
			System.out.println("the largest:" + c);
		else
	
	else {
		if (b >= c )
		System.out.printf("the largest :" + b);
		else 
			System.out.println("largest :"  + c );
	}
		sc.close();
	}

}
