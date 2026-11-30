public class OccurrenceString {
    public static void strStr(String haystack , String needle){
        int n = haystack.length();
        int count = 0;
        int j=0;
        int start =0;
        for(int i=0;i<n;i++){
            if(j<needle.length()&&haystack.charAt(i)== needle.charAt(j)){
                count++;
                j++;
                if(count==needle.length()){
                    System.out.println(start);
                    return;
                }
            }else{
                count =0;
                j=0;
               if (haystack.charAt(i) == needle.charAt(0)) {
                    start = i;
                    count = 1;
                    j = 1;
                }else{
                    start = i+1;
                }
            }
        }
       System.out.println("-1");
    }
    public static void main(String[] args) {
        String haystack ="leetcode";
        String needle ="leeto";
        strStr(haystack, needle);
    }
}
