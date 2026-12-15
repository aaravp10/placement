public class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] output = new int[n - k + 1];
        java.util.ArrayDeque<Integer> dq = new java.util.ArrayDeque<>();
        int idx = 0;

        for (int i = 0; i < n; i++) {
            // Drop indices that have fallen out of the current window [i - k + 1, i]
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Maintain decreasing order of values in the deque
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            // Window is complete starting at index k - 1
            if (i >= k - 1) {
                output[idx++] = nums[dq.peekFirst()];
            }
        }

        return output;
    }
}