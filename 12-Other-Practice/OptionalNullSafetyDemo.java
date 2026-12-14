import java.util.Optional;
public class OptionalNullSafetyDemo {
    public static void main(String[] args) {
        Optional<String> opt = Optional.ofNullable(null);
        System.out.println("Value: " + opt.orElse("Default Value"));
    }
}
