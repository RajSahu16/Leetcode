public class Switcher {
    public static int bulbSwitch(int n) {
        int count = 0;

        while ((count + 1) * (count + 1) <= n) {
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(bulbSwitch(n));
    }
}