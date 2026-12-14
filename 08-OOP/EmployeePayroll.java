public class EmployeePayroll {
    String name; double basic;
    EmployeePayroll(String name, double basic) { this.name = name; this.basic = basic; }
    double netSalary() { return basic + (0.20 * basic) + (0.10 * basic); }
    public static void main(String[] args) {
        EmployeePayroll e = new EmployeePayroll("Vikram", 50000);
        System.out.println(e.name + " Net Salary: " + e.netSalary());
    }
}
