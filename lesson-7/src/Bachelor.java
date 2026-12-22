public class Bachelor {
    protected String firstName;
    protected String lastName;
    protected String department;
    protected double gpa;

    public Bachelor(String firstName, String lastName, String department, double gpa) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.gpa = gpa;
    }

    public double withdrawScholarship() {
        if (this.gpa <= 5.0) {
            System.out.println(1900);
            return 1900;
        } else {
            System.out.println(2000);
            return 2000;
        }
    }
}
