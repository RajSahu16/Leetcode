import java.util.*;

public class PowerOfFour {
    public static boolean isPowerOfTwo(int n) {
        long sum = 1;
        for (int i = 0; i < n; i++) {
            if (sum == n) {
                return true;
            } else if (sum > n) {
                return false;
            }
            sum = sum * 4;
        }
        return false;
    }

    public static void main(String[] args) {
        int n = 16;
        System.out.println(isPowerOfTwo(n));
    }
}
