import java.util.*;

public class SumDiffrence {
    public static int differenceOfSums(int n, int m) {
        int count1 = 0;
        int count2 = 0;
        for (int i = 1; i <= n; i++) {
            if (i % m == 0) {
                count1 = count1 + i;
            } else {
                count2 = count2 + i;
            }

        }
        return count2 - count1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println(differenceOfSums(n, m));
    }
}
