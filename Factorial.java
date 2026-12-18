public class Factorial {
    public static int trailingZeroes(int n) {
        int trailingzeros = 0;
        while (n >= 5) {
            n /= 5;
            trailingzeros += n;
        }
        return trailingzeros;
    }

    public static void main(String[] args) {
        int n = 3;
        System.out.println((trailingZeroes(n)));
    }
}
