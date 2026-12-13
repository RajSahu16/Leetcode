public class ArrivalTime {
    public static int findDelayedArrivalTime(int arrivalTime, int delayedTime) {

        int ans = arrivalTime + delayedTime;

        return ans % 24;
    }

    public static void main(String[] args) {
        int arrivalTime = 15;
        int delayedTime = 5;
        System.out.println(findDelayedArrivalTime(arrivalTime, delayedTime));
    }
}
