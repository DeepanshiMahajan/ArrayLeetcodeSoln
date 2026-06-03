import java.util.Arrays;

public class SortColors {

    public void sort(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        int mid = 0;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 0, 1, 0, 2};

        SortColors obj = new SortColors();
        obj.sort(nums);

        System.out.println(Arrays.toString(nums));
    }
}