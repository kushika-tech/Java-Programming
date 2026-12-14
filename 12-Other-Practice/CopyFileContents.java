import java.nio.file.*;
public class CopyFileContents {
    public static void main(String[] args) throws Exception {
        Path src = Files.createTempFile("src", ".txt");
        Files.writeString(src, "Backup content");
        Path dst = Paths.get(src.toString() + ".bak");
        Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Copied: " + Files.readString(dst));
    }
}
