public class AddDigit {
    public static int addDigits(int num) {
        if (0 <= num && num < 10) {
            return num;
        }
        int sum = 0;

        while (num > 0) {
            int x = num % 10;
            num = num / 10;
            sum = x + sum;
        }
        num = sum;
        return addDigits(num);

    }

    public static void main(String[] args) {
        int num = 10;
        System.out.println(addDigits(num));
    }
}