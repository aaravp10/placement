package com.srm;
public class DuplicateCheckDemo {

	public static void main(String[] args) {
		int [] arr = {5, 3, 8, 4, 9};
		boolean hasDuplicate = false;
		outer:
		for(int i = 0; i< arr.length; i++) {
			for(int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					hasDuplicate = true;
					break outer;
				}
			}
		}
		System.out.println(hasDuplicate ? "Array has duplicates": "All elements are unique");
	}

}
