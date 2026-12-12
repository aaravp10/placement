package com.srm;

import java.util.*;

public class demo3 {
    public static void main(String[] args) {
    	
    	        int[] arr = {2, 4, 6, 8, 10};
    	        Set<Integer> set = new HashSet<>();
    	        int sum = 0;

    	        for (int num : arr) {
    	            sum += num;
    	            set.add(sum);
    	            System.out.print(sum + " ");
    	        }
    	    }
    	}