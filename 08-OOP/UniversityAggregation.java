import java.util.*;
class Professor { String name; Professor(String name) { this.name = name; } }
public class UniversityAggregation {
    String dept; List<Professor> profs;
    UniversityAggregation(String dept, List<Professor> profs) { this.dept = dept; this.profs = profs; }
    public static void main(String[] args) {
        UniversityAggregation cs = new UniversityAggregation("CS", List.of(new Professor("Dr. Rao"), new Professor("Dr. Sen")));
        System.out.println(cs.dept + " Faculty Count: " + cs.profs.size());
    }
}
