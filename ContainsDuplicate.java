// import java.util.*;
// public class ContainsDuplicate {
//     public static void SearchDuplicate(int nums[]){
//         for(int i=0;i<nums.length;i++){
//              for(int j=i+1;j<nums.length;j++){
//                 if(nums[i]==nums[j]){
//                     System.out.println("true");
//                     return ;
                
//                 }
//              }}
//             System.out.println("false");
        
//     }
//     public static void main(String[] args) {
//         int nums[]={1,2,3,1};
//            SearchDuplicate(nums);
//     }
// }
import java.util.*;
public class ContainsDuplicate {
    public static int largestnum(int n[]){
        int larg = Integer.MIN_VALUE;
        for(int i=0;i<n.length-1;i++){
          if(n[i]>larg){
            larg=n[i];
          }
           }
           return larg;
    }
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int n []={3,3,6,1};
System.out.println(largestnum(n));
}
}