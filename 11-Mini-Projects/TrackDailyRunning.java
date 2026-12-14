public class TrackDailyRunning {
    public static void main(String[] args) {
        double[] km = {3.5, 5.0, 4.2, 6.0, 0.0, 7.5, 5.0};
        double total = 0;
        for (double d : km) total += d;
        System.out.printf("Weekly Distance: %.2f km | Daily Avg: %.2f km%n", total, total / km.length);
    }
}
