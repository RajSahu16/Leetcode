public class KStep {
    public static void simulateArray(int nums[], int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                count = 0;
            } else {
                if (nums[i] > nums[i - 1]) {
                    count++;
                } else {
                    count = -1;
                }
            }

            if (nums[i] <= nums[i + 1]) {
                count--;
            } else {
                count++;
            }
            nums[i] = nums[i] + count;
            count = 0;
        }
        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]);

        }
    }

    public static void main(String[] args) {
        int[] nums = { 3, 1, 2, 4, 2 };
        int k = 1;
        simulateArray(nums, k);
    }
}
