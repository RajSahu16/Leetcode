import java.util.*;

public class LeftRightSum {
    public static int[] leftRightDifference(int[] nums) {
        int sum = 0;
        int n = nums.length;
        int a[] = new int[n];
        int b[] = new int[n];
        int ans[] = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                sum = nums[j] + sum;
            }
            a[i] = sum;
            sum = 0;
            for (int k = 0; k < i; k++) {
                sum = nums[k] + sum;
            }
            b[i] = sum;
            sum = 0;
            ans[i] = Math.abs(a[i] - b[i]);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = { 10, 4, 8, 3 };
        System.out.println(leftRightDifference(nums));
    }
}