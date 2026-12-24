import java.util.Arrays;

public class Main {

    public static int[] smallerNumbersThanCurrent(int[] nums) {
        int count = 0;
        int x[] = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {

                if (nums[i] > nums[j]) {
                    count++;
                }
            }

            x[i] = count;
            count = 0;
        }

        return x;
    }

    public static void main(String[] args) {

        int nums[] = { 8, 1, 2, 2, 3 };

        int result[] = smallerNumbersThanCurrent(nums);

        System.out.println(Arrays.toString(result));
    }
}