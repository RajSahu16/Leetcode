public class Prefix {
    public static boolean isPrefixString(String s, String[] words) {
        String x = "";
        for (int i = words.length - 1; i >= 0; i--) {
            x = words[i] + x;
        }
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != x.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = { "i", "love", "leetcode" };
        System.out.println(isPrefixString(s, words));
        String x = "";
        for (int i = words.length - 1; i >= 0; i--) {
            x = words[i] + x;
        }
        System.out.println(x);
    }
}
