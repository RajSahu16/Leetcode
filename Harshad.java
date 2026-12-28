public class Harshad {
    public static int sumOfTheDigitsOfHarshadNumber(int x) {
        int y = x;
        int sum = 0;
        while (x > 0) {
            sum = (x % 10) + sum;
            x = x / 10;
        }
        if (y % sum == 0) {
            return sum;
        }
        return -1;
    }

    public static void main(String[] args) {
        int x = 18;
        System.out.println(sumOfTheDigitsOfHarshadNumber(x));
    }
}