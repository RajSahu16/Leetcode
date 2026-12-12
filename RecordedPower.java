
public class RecordedPower {
    public static boolean reorderedPowerOf2(int n) {

        for (long i = 1; i <= 1000000000L; i *= 2) {

            if (count(n).equals(count((int) i))) {
                return true;
            }
        }

        return false;
    }

    public String count(int n) {
        int[] arr = new int[10];

        while (n > 0) {
            arr[n % 10]++;
            n = n / 10;
        }

        return java.util.Arrays.toString(arr);
    }

    public static void main(String[] args) {
        int n = 10;
        reorderedPowerOf2(n);
    }
}