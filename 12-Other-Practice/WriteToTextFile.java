import java.nio.file.*;
public class WriteToTextFile {
    public static void main(String[] args) throws Exception {
        Path p = Files.createTempFile("demo", ".txt");
        Files.writeString(p, "Hello File I/O in Java!");
        System.out.println("Written to: " + p);
    }
}
