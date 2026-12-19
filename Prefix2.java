public class Prefix2 {
    public static boolean isPrefixString(String s, String[] words) {
        String x = "";

        for (int i = 0; i < words.length; i++) {

            x = x + words[i];

            if (x.equals(s)) {
                return true;
            }

            if (x.length() > s.length()) {
                return false;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = { "i", "love", "leetcode" };
        System.out.println(isPrefixString(s, words));

    }
}