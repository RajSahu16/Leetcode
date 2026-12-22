import java.util.Arrays;

public class Closest {
    public static int threeSumClosest(int[] nums, int target) {
        int closest = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                for (int k = j + 1; k < nums.length; k++) {

                    int sum = nums[i] + nums[j] + nums[k];

                    if (Math.abs(target - sum) < Math.abs(target - closest)) {

                        closest = sum;
                    }

                    if (sum == target) {
                        return sum;
                    }
                }
            }
        }

        return closest;
    }

    public static void main(String[] args) {
        int nums[] = { -1, 2, 1, -4 };
        int target = 1;
        System.out.println(nums[nums.length / 2]);
    }
}
