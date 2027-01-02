public class EvenNumber {
    public static int findNumbers(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            String x = "" + nums[i];
            if (x.length() % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 12, 345, 2, 6, 7896 };
        System.out.println(findNumbers(nums));
    }
}
