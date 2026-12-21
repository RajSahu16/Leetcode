public class MultiplyS {
    public static String multiply(String num1, String num2) {
        long nu1 = 0;
        long nu2 = 0;
        for (int i = 0; i < num1.length(); i++) {
            nu1 = (num1.charAt(i) - '0') + nu1;
            if (num1.length() - 1 == i) {
                break;
            } else {
                nu1 *= 10;
            }
        }
        for (int i = 0; i < num2.length(); i++) {
            nu2 = (num2.charAt(i) - '0') + nu2;
            if (num2.length() - 1 == i) {
                break;
            } else {
                nu2 *= 10;
            }
        }
        long result = (long) nu1 * nu2;
        String mul = String.valueOf(result);

        return mul;
    }

    public static void main(String[] args) {
        String num1 = "498828660196";
        String num2 = "840477629533";
        System.out.println(multiply(num1, num2));
    }
}
