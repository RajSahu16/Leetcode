import java.util.*;

public class StringToInteger {
    public static int myAtoi(String s) {
              int a[]=new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            if (0 <= s.charAt(i) || s.charAt(i) <= 9||s.charAt(i)=='-'||s.charAt(i)=='+' ) {
                   a[i]=s.charAt(i);
        }else if()
        return 
    }

    public static void main(String[] args) {
        String s = " -042";
        System.out.println(s.charAt(2));
    }
}
