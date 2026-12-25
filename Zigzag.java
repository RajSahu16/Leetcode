public class Zigzag {
    public static String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        String x = "";
        int k = 2 * numRows - 2;

        for (int i = 0; i < numRows; i++) {

            for (int j = i; j < s.length(); j += k) {

                x = x + s.charAt(j);

                if (i != 0 && i != numRows - 1) {

                    int next = j + k - 2 * i;

                    if (next < s.length()) {
                        x = x + s.charAt(next);
                    }
                }
            }
        }

        return x;
    }

    public static void main(String[] args) {
        String s = "PAYPALISHIRING";
        int numRows = 3;

        System.out.println(convert(s, numRows));
    }
}