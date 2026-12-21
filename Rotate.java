public class Rotate {
    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        for (int i = 0; i < k; i++) {
            int temp = nums[n - 1];
            for (int j = n - 1; j > 0; j--) {
                nums[j] = nums[j - 1];
            }
            nums[0] = temp;
        }
        for (int i = 0; i < n; i++) {
            System.out.print(nums[i]);
            if (i == n - 1) {
                break;
            } else {
                System.out.print(",");
            }
            // System.out.print(nums[i]+" ");
        }

    }

    public static void main(String[] args) {
        int[] nums = new int[] { 1, 2, 3, 4, 5, 6, 7 };
        int k = 3;
        rotate(nums, k);
    }
}