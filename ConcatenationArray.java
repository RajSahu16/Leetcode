import java.util.*;

public class ConcatenationArray {

    public static void cont(int[] Nums) {
        int n = Nums.length;
        int j = 0;
        int arr[] = new int[n * 2];
        for (int i = 0; i < n * 2; i++) {
            if (i < n) {
                arr[i] = Nums[i];
            } else {
                arr[i] = Nums[j];
                j++;

            }
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int Nums[] = { 1, 2, 1 };
        cont(Nums);
    }
}
