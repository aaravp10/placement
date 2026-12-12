package com.srm;

public class slidingwindow {

	public static void main(String[] args) {
		int[] exp = {10000, 20000, 35000, 10000, 25000, 40000, 12000};
        int k = 3, sum = 0, max = 0;
        for (int r = 0; r < exp.length; r++) {
            sum += exp[r];
            if (r >= k - 1) {
                max = Math.max(max, sum);
                sum -= exp[r - k + 1];
            }
        }
        System.out.println(max);
    }
}
	}

}
