import java.nio.file.*;
public class ReadFromTextFile {
    public static void main(String[] args) throws Exception {
        Path p = Files.createTempFile("read", ".txt");
        Files.writeString(p, "Line 1\nLine 2");
        System.out.println(Files.readAllLines(p));
    }
}
