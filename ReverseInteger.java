import java.util.*;

public class ReverseInteger {
    public static int Find(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 1 + i; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return nums[i];
                }

            }
        }
        return -1;
    }

    public static int reverse(int x) {

        int rev = 0;

        while (x != 0) {

            int digit = x % 10;
            x = x / 10;

            if (rev > Integer.MAX_VALUE / 10 ||
                    rev < Integer.MIN_VALUE / 10) {
                return 0;
            }

            rev = rev * 10 + digit;
        }

        return rev;
    }

    public static void main(String[] args) {
        int x = -123;
        int[] nums = { 19, 18, 18, 18, 91 };
        System.out.println(reverse(x));
    }
}
