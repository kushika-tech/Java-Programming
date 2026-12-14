import java.util.List;
public class StreamsMapFilterReduce {
    public static void main(String[] args) {
        int sumEvenSquares = List.of(1, 2, 3, 4, 5, 6).stream()
            .filter(n -> n % 2 == 0).map(n -> n * n).reduce(0, Integer::sum);
        System.out.println("Sum of squares of evens: " + sumEvenSquares);
    }
}
