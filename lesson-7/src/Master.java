public class Master {
    private String firstName;
    private String lastName;
    private String department;
    private double gpa;

    public Master(String firstName, String lastName, String department, double gpa) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.gpa = gpa;
    }

    public double withdrawScholarship() {
        if (this.gpa <= 5.0) {
            System.out.println(1900);
            return 2200;
        } else {
            System.out.println(2000);
            return 2500;
        }
    }
}
