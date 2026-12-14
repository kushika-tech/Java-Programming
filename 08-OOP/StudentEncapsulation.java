public class StudentEncapsulation {
    private String name;
    private int marks;
    public void setName(String name) { this.name = name; }
    public void setMarks(int marks) { if (marks >= 0 && marks <= 100) this.marks = marks; }
    public String getInfo() { return name + ": " + marks; }
    public static void main(String[] args) {
        StudentEncapsulation s = new StudentEncapsulation();
        s.setName("Ananya"); s.setMarks(92);
        System.out.println(s.getInfo());
    }
}
