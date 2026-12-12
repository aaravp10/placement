package com.srm;


import java.util.ArrayList;

public class index {
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();

       
        arr.add(10);
        arr.add(20);
        arr.add(30);

       
        arr.add(0, 5);

        
        arr.add(40);

        System.out.println(arr);
    }
}
