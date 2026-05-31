public class MajorityElement {

    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }

            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }

    public static void main(String[] args) {
        MajorityElement sol = new MajorityElement();
        int[] nums = {3, 2, 3};

        System.out.println("Majority Element: " + sol.majorityElement(nums));
    }
}