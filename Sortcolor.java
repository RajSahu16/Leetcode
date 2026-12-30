public class Sortcolor {
    public static void sortColors(int[] nums) {
        int i = 0;
        int n = nums.length - 1;
        while (i < n) {
            for (int j = 0; j < n; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
            i++;
        }
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 2, 0, 2, 1, 1, 0 };
        sortColors(nums);
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}