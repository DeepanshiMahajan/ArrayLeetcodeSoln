public class DuplicateNo {

    public static int findDuplicate(int[] nums) {

        // Initialize slow and fast pointers
        int slow = nums[0];
        int fast = nums[0];

        // Phase 1: Find the meeting point inside the cycle
        while (true) {
            slow = nums[slow];           // Move one step
            fast = nums[nums[fast]];     // Move two steps

            if (slow == fast) {
                break;
            }
        }

        // Phase 2: Find the start of the cycle (duplicate number)
        slow = nums[0];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {

        int[] nums = {1, 3, 4, 2, 2};

        int duplicate = findDuplicate(nums);

        System.out.println("Duplicate number: " + duplicate);
    }
}