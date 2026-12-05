public class SetMismatch {
    public static void findErrorNums(int[] nums) {

        // Missing number
        for (int i = 1; i <= nums.length; i++) {
            boolean found = false;

            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.print(i + ",");
                break;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    System.out.println(nums[i]);
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        int nums[] = { 2, 1, 2 };
        findErrorNums(nums);
    }
}