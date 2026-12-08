import java.util.*;

public class Strivers {
    public static void intersectionArray(int[] nums1, int[] nums2) {
        int n = 0;
        int count[] = new int[nums2.length - n];
        int counter = 0;

        for (int i = 0; i < nums2.length; i++) {
            for (int j = 0; j < nums1.length; j++) {
                if (nums2[i] == nums1[j]) {
                    counter++;
                }
            }
            if (counter > 0) {
                count[i] = counter;
            } else {
                n++;
            }
            counter = 0;
        }
        for (int i = 0; i < nums2.length - n; i++) {
            System.out.print(count[i] + " ");
        }
    }

    public static void main(String[] args) {
        int[] nums1 = { 1, 2, 2, 3, 5 };
        int[] nums2 = { 1, 2, 7 };
        intersectionArray(nums1, nums2);
    }
}
