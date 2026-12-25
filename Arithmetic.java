import java.util.Arrays;

public class Arithmetic {
    public static boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
        int n = arr[0] - arr[1];
        for (int i = 0; i < arr.length - 1; i++) {
            if ((arr[i] - arr[i + 1]) != n) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = new int[] { 3, 5, 1 };
        System.out.println(canMakeArithmeticProgression(arr));
    }
}