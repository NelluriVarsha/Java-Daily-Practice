import java.util.*;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i : nums2) {
            while (!st.isEmpty() && i > st.peek()) {
                int r = st.pop();
                hm.put(r, i);
            }
            st.push(i);
        }

        while (!st.isEmpty()) {
            int r = st.pop();
            hm.put(r, -1);
        }

        int[] a = new int[nums1.length];
        for (int j = 0; j < nums1.length; j++) {
            a[j] = hm.get(nums1[j]);
        }

        return a;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int m = s.nextInt();
        int n = s.nextInt();

        int[] nums1 = new int[m];
        int[] nums2 = new int[n];

        for (int i = 0; i < m; i++) {
            nums1[i] = s.nextInt();
        }
        for (int i = 0; i < n; i++) {
            nums2[i] = s.nextInt();
        }

        Solution sol = new Solution();
        int[] result = sol.nextGreaterElement(nums1, nums2);

        for (int val : result) {
            System.out.print(val + " ");
        }
    }
}
