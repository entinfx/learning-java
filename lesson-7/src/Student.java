public class Student {
    public static int count = 0;

    protected String firstName;
    protected String lastName;
    protected String department;
    protected double gpa;

    public Student(String firstName, String lastName, String department, double gpa) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.gpa = gpa;

        count++;
    }

    public double withdrawScholarship() {
        if (this.gpa <= 3.5) {
            System.out.println(1900);
            return 1900;
        } else {
            System.out.println(2000);
            return 2000;
        }
    }
}
