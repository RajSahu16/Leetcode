import java.util.Scanner;

public class Sqrt {
    public static int mySqrt(int x) {
        if (x == 0) {
            return 0;
        }
        for (int i = 0; i < x; i++) {
            long sqr = (long) i * i;
            if (sqr > x) {
                return i - 1;
            }
            if (sqr == x) {
                return i;
            }

        }
        return 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println(mySqrt(x));
    }
}
