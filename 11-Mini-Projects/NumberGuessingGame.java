import java.util.Random;
public class NumberGuessingGame {
    public static void main(String[] args) {
        int secret = new Random().nextInt(10) + 1, guess = 7;
        System.out.println("Secret: " + secret + " | Guess: " + guess + " -> " + (secret == guess ? "Match!" : "Try again"));
    }
}
