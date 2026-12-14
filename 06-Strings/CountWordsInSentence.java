public class CountWordsInSentence {
    public static void main(String[] args) {
        String s = "Java programming builds strong logic";
        System.out.println("Word count: " + s.trim().split("\\s+").length);
    }
}
