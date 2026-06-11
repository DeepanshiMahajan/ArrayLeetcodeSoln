import java.util.*;

public class SlidingWindow {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || k <= 0) return new int[0];

        int n = nums.length;
        int[] ans = new int[n - k + 1];
        int idx = 0;

        Deque<Integer> dq = new ArrayDeque<>(); // Deque stores indices

        for (int i = 0; i < n; i++) {

            // Remove out of window elements
            if (!dq.isEmpty() && dq.getFirst() <= i - k) {
                dq.removeFirst();
            }

            // Remove smaller elements than current element
            while (!dq.isEmpty() && nums[dq.getLast()] <= nums[i]) {
                dq.removeLast();
            }

            dq.addLast(i); // Insert current index

            if (i >= k - 1) {
                ans[idx++] = nums[dq.getFirst()];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        int[] result = maxSlidingWindow(nums, k);

        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}