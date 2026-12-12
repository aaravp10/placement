package com.srm;

import java.util.Arrays;

public class ArrayOperations {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int[] arr1 = { 10, 20, 30, 40 };
		int position = 2;
		int value = 25;
		int[] newArr1 = new int[arr1.length + 1];

		for (int i = 0; i < position; i++) {
			newArr1[i] = arr1[i];
		}
		newArr1[position] = value;
		for (int i = position; i < arr1.length; i++) {
			newArr1[i + 1] = arr1[i];
		}
		System.out.println("1 Insert " + Arrays.toString(newArr1));

		int[] arr2 = { 10, 20, 30, 40, 50 };
		position = 2;
		int[] newArr2 = new int[arr2.length - 1];
		for (int i = 0; i < position; i++) {
			newArr2[i] = arr2[i];
		}
		for (int i = position; i < arr2.length - 1; i++) {
			newArr2[i] = arr2[i + 1];
		}
		System.out.println("2. Delete " + Arrays.toString(newArr2));
	
		int[] arr3 = {10, 20, 30, 40, 50};
		int first = arr3[0];
		for (int i = 0; i < arr3.length -1; i++) {
			arr3[i] = arr3[i + 1];
		}
		arr3[arr3.length - 1] = first;
		System.out.println("3. Left Rotation" + Arrays.toString(arr3));
		
		int[] arr4 = {10, 20, 30, 40, 50};
		for (int y = 0; y<2; y++) {
		int last = arr4[arr4.length-1];
		
		for(int i = arr4.length - 1; i >= 1; i--)
		 {
			arr4[i] = arr4[i - 1];
		}
		arr4[0] = last;
		System.out.println("4. Right Rotation" + Arrays.toString(arr4));
		}
		int[] arr5 = { 0, 10, 0, 20, 30};
		int index = 0;
		for(int i =0; i < arr5.length; i++) {
			if (arr5[i] != 0) {
				arr5[index] = arr5[i];
				index++;
			}
		}
		while (index < arr5.length) {
			arr5[index]= 0;
			index++;
		}
		System.out.println("5. Move Zeros: " +Arrays.toString(arr5));
	
		int[] arr6 = {12, 13, 14, 15};
		int n = 5;
		int sum = 0;
		int total = ((arr6[0]+ arr6.length -1) * n/2);
		for (int i = 0; i< arr6.length;i++) {
			sum = sum + arr6[i];
		}
		int missing = total - sum;
		System.out.println("6. Missing number" + missing);
		
		int[] arr7 = {2,4,6,8};
		int target = 10;
		System.out.println("7.Pair Sum");
		for (int i = 0; i< arr7.length;i++)
		{
			for (int j = i + 1; j < arr7.length;j++) {
				if (arr7[i] + arr7[j] == target) {
					System.out.println(arr7[i] + " + " + arr7[j] + " = " + target);
				}
			}
		}
		
		int[] arr8a = {10, 20, 30};
		int[] arr8b = {40, 50, 60};
		
		int[] merged = new int[arr8a.length + arr8b.length];
		for(int i = 0; i < arr8a.length; i++) {
			merged[i] = arr8a[i];
		}
		for(int i = 0; i < arr8b.length; i++){
			merged[arr8a.length + i] = arr8b[i];
		}
			System.out.println("8. Merged Array" + Arrays.toString(merged));
		int [] arr9 = { 10,10,20,20,30};
		int uniqueIndex = 1;
		for(int i = 1; i < arr9.length;i++) {
			if (arr9[i] != arr9[i-1]) {
				arr9[uniqueIndex] = arr9[i];
				uniqueIndex++;
			}
		}
		System.out.println("9. Remove Duplicates");
		for (int i = 0; i < uniqueIndex; i++) {
			System.out.println(arr9[i] + " ");
		}
		System.out.println();
	int[] arr10 = {10, 20, 30, 40};
	int [] prefix = new int[arr10.length];
	prefix[0] = arr10[0];
	for (int i = 1 ; i < arr10.length;i++) {
		prefix [i]  = prefix[i - 1] + arr10[i];
		System.out.println("10. Prefix Sum" + Arrays.toString(prefix));
	
int[] arr = {1, 3, 2, 5, 2, 2, 1, 1};
		
		for(int E = 1; E < arr.length - 1; E++) {
			int leftSum = 0;
			for(int x = 0; x < E; x++)
				leftSum += arr[x];
			int rightSum = 0;
			for(int x = E + 1; x < arr.length; x++)
				rightSum += arr[x];
			if( leftSum == rightSum ) {
				System.out.println("Equi Index: " + arr[E]);
			}
		}
	}
	}}