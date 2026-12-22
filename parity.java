import java.util.Arrays;

public class parity {
    public static int[] transformArray(int[] nums) {
        int count1 = 0;
        int count2 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                // nums[i] = 0;
                count1++;
            } else {
                // nums[i] = 1;
                count2++;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (i < count1) {
                nums[i] = 0;
            } else {
                nums[i] = 1;
            }
        }

        // Arrays.sort(nums);
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = { 4, 3, 2, 1 };
        System.out.println(transformArray(nums));
    }
}
