import java.util.*;
public class PalindromeNum {
   public static  void isPalindrome(int x)  {
           int n =0;
           int rev = x;
           while (x>0) {
            int num = x%10;
            n = n*10+num;
            x =x/10;
              }
              if(n==rev){
                System.out.println("true");
                // return  true;
              }
              else{
                System.out.println("false");
                // return false;
              }


   }
     public static void main(String[] args) {
        int x = -121;
            isPalindrome(x);
    }
}
