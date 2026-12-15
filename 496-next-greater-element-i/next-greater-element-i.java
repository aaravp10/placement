import java.util.*;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreaterMap = new HashMap<>();
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = nums2.length - 1; i >= 0; i--) {
            int current = nums2[i];
            while (!st.isEmpty() && st.peek() <= current) {
                st.pop();
            }
            nextGreaterMap.put(current, st.isEmpty() ? -1 : st.peek());
            st.push(current);
        }

        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            ans[i] = nextGreaterMap.get(nums1[i]);
        }
        return ans;
    }
}