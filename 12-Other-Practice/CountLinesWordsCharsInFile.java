public class CountLinesWordsCharsInFile {
    public static void main(String[] args) {
        String content = "Hello Java\nWelcome to coding";
        System.out.println("Lines: " + content.split("\n").length + ", Words: " + content.split("\\s+").length);
    }
}
