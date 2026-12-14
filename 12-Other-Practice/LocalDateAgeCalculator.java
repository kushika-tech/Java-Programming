import java.time.*;
public class LocalDateAgeCalculator {
    public static void main(String[] args) {
        LocalDate dob = LocalDate.of(2002, 5, 15);
        Period age = Period.between(dob, LocalDate.now());
        System.out.println("Age: " + age.getYears() + " years");
    }
}
