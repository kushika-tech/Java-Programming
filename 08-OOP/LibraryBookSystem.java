public class LibraryBookSystem {
    String title; boolean issued;
    LibraryBookSystem(String title) { this.title = title; }
    void issue() { if (!issued) { issued = true; System.out.println(title + " issued."); } }
    void returnBook() { issued = false; System.out.println(title + " returned."); }
    public static void main(String[] args) {
        LibraryBookSystem b = new LibraryBookSystem("Clean Code");
        b.issue(); b.returnBook();
    }
}
