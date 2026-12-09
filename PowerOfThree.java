import java.util.*;

public class PowerOfThree {
    public static boolean isPowerOfTwo(int n) {
        long sum = 1;
        for (int i = 0; i < n; i++) {
            if (sum == n) {
                return true;
            } else if (sum > n) {
                return false;
            }
            sum = sum * 3;
        }
        return false;
    }

    public static void main(String[] args) {
        int n = -1;
        System.out.println(isPowerOfTwo(n));
    }
}
