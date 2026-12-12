package com.srm;

public class ArraySumAverageDemo {
	int [] scores = {10, 20, 40, 60, 70};
	int sum = 0;
	public void sumWithArray() {
		for (int score : scores) {
			sum += score;
		}
		System.out.println("sum = " + sum);
	}
	public void avgwithArray() {
		double average = (double) sum / scores.length;
		System.out.printf("Average = %.2f%n",average);
		System.out.printf("average = %f %n",average);
	}
	public static void main(String[] args)
	{
		ArraySumAverageDemo aa = new ArraySumAverageDemo();
		aa.sumWithArray();
	}
}
