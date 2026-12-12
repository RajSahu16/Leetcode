public class MaxAchievableNum {
    public static int theMaxAchievablex(int nums, int t) {
        return nums + t * 2;
    }

    public static void main(String[] args) {
        int nums = 4;
        int t = 1;
        System.out.println(theMaxAchievablex(nums, t));
    }
}
