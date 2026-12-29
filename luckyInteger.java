
public class luckyInteger {
    public static int findLucky(int[] arr) {

        int[] freq = new int[501];

        // Step 1: Count frequency
        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }

        // Step 2: Find largest lucky integer
        for (int i = 500; i >= 1; i--) {

            if (freq[i] == i) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 2, 2, 3, 4 };
        System.out.println(findLucky(arr));
    }
}
