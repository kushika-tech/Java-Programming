public class HangmanWordGame {
    public static void main(String[] args) {
        String word = "JAVA", guessed = "JA";
        for (char c : word.toCharArray()) System.out.print((guessed.indexOf(c) != -1 ? c : '_') + " ");
    }
}
