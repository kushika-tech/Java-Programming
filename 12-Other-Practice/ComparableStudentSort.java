import java.util.*;
public class ComparableStudentSort implements Comparable<ComparableStudentSort> {
    String name; int marks;
    ComparableStudentSort(String n, int m) { name = n; marks = m; }
    public int compareTo(ComparableStudentSort o) { return Integer.compare(o.marks, this.marks); }
    public String toString() { return name + ":" + marks; }
    public static void main(String[] args) {
        List<ComparableStudentSort> list = new ArrayList<>(List.of(new ComparableStudentSort("Raj", 82), new ComparableStudentSort("Simran", 94)));
        Collections.sort(list);
        System.out.println(list);
    }
}
