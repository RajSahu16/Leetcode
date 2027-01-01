// Parent class jo LeetCode backend mein provide karta hai
class VersionControl {
    private int badVersion;

    public VersionControl(int badVersion) {
        this.badVersion = badVersion;
    }

    public boolean isBadVersion(int version) {
        return version >= badVersion;
    }
}

public class Solution extends VersionControl {

    public Solution(int badVersion) {
        super(badVersion);
    }

    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;
        int ans = n;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid) == true) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int n = 5; // Total versions
        int bad = 4; // Pehla bad version (test case ke liye)

        Solution sol = new Solution(bad);
        int result = sol.firstBadVersion(n);

        System.out.println("First Bad Version: " + result);
    }
}