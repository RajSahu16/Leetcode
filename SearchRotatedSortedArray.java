// import java.util.*;
// public class SearchRotatedSortedArray {

//     public static void Search (int nums[],int target){
//         for(int i=0;i<nums.length;i++){
//             if(nums[i]==target){
//                 System.out.println(i);
//                 break;
//             }
//             else{
//                 System.out.println("-1");
//             }
//         }
//     }
//     public static void main(String[] args) {
//     int nums[]={4,5,6,7,0,1,2};

//     Search(nums,4);
//     }
// }
import java.util.*;

public class SearchRotatedSortedArray {

    public static int cont(int[] Nums) {
        int n = Nums.length;
        int j = 0;
        int arr[] = new int[n * 2];
        for (int i = 0; i < n * 2; i++) {
            if (i < n) {
                arr[i] = Nums[i];
            } else {
                arr[i] = Nums[j];
                j++;

            }
            System.out.print(arr[i] + " ");
        }
        return  arr[i];


        

    }

    public static void main(String[] args) {
        int Nums[] = { 1, 2, 1 };
        cont(Nums);
    }
}