public class seclarge {
    public static int secondHighest(String s) {
        int lar = -1;
        int sec = -1;
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int dig = ch - '0';
                if (dig > lar) {
                    sec = lar;
                    lar = dig;
                } else if (dig < lar && dig > sec) {
                    sec = dig;
                }
            }
        }
        return sec;
    }

    public static void main(String[] args) {
        String s = "dfa112afd";
        // System.out.println(s.charAt(0));
        System.out.println(secondHighest(s));

    }
}
