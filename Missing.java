import java.util.Arrays;

public class Missing {
    public static int missingNumber(int[] nums) {
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            if (i != nums[i]) {
                return i;
            }
        }
        int x = nums.length;
        return x;
    }

    public static void main(String[] args) {
        int[] nums = { 0, 1 };
        System.out.println(missingNumber(nums));
    }
}
