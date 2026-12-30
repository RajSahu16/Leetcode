import java.util.Arrays;

public class FirstMissing {
    public static int firstMissingPositive(int[] nums) {

        Arrays.sort(nums);

        int x = -1;

        for (int j = 0; j < nums.length; j++) {
            if (nums[j] == 1) {
                x = j;
                break;
            }
        }

        if (x == -1) {
            return 1;
        }

        int expected = 2;

        for (int j = x + 1; j < nums.length; j++) {

            if (nums[j] == expected) {
                expected++;
            }
        }

        return expected;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 1, 2, 0 };
        System.out.println(firstMissingPositive(nums));
    }
}