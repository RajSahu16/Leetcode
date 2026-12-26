public class HappyNum {
    public static boolean isHappy(int n) {
        while (n != 1 && n != 4) {
            int sum = 0;
            int last = 0;
            while (n > 0) {
                last = n % 10;
                n = n / 10;
                sum = sum + last * last;
            }
            n = sum;
        }
        if (n == 1)
            return true;
        else
            return false;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(isHappy(n));

    }
}