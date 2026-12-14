public class EnumTrafficAndDays {
    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }
    public static void main(String[] args) {
        Day today = Day.SAT;
        System.out.println(today + " is weekend? " + (today == Day.SAT || today == Day.SUN));
    }
}
