import java.util.HashMap;

public class SubarraySumEqualsK {

    public static int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Base case: prefix sum 0 occurs once
        map.put(0, 1);

        int preSum = 0;
        int count = 0;

        for (int num : nums) {
            preSum += num;

            // Check if there exists a previous prefix sum
            // such that currentSum - previousSum = k
            if (map.containsKey(preSum - k)) {
                count += map.get(preSum - k);
            }

            // Store current prefix sum
            map.put(preSum, map.getOrDefault(preSum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1};
        int k = 2;

        int result = subarraySum(nums, k);

        System.out.println("Number of subarrays with sum " + k + " = " + result);
    }
}