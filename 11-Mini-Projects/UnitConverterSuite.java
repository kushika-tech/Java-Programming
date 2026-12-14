public class UnitConverterSuite {
    static double kmToMiles(double km) { return km * 0.621371; }
    static double kgToPounds(double kg) { return kg * 2.20462; }
    public static void main(String[] args) {
        System.out.printf("10 km = %.2f miles | 70 kg = %.2f lbs%n", kmToMiles(10), kgToPounds(70));
    }
}
