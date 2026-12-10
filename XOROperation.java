public class XOROperation {
    public static int xorOperation(int n, int start) {
        int x = 0;
        for (int i = 0; i < n; i++) {
            // int str2=start+2
            x = start ^ x;
            start = start + 2;
        }
        return x;
    }

    public static void main(String[] args) {
        int n = 5;
        int start = 0;
        System.out.println(xorOperation(n, start));
    }
}
