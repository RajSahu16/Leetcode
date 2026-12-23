public class ValidPalin {

    public static boolean isPalindrome(String s) {

        String[] a = new String[s.length()];
        int j = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = Character.toLowerCase(s.charAt(i));

            if (Character.isLetterOrDigit(ch)) {
                a[j] = String.valueOf(ch);
                j++;
            }
        }

        int left = 0;
        int right = j - 1;

        while (left < right) {

            if (!a[left].equals(a[right])) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String s = "A man, a plan, a canal: Panama";

        System.out.println(isPalindrome(s));
    }
}