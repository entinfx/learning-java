public class Master extends Student {
    public Master(String firstName, String lastName, String department, double gpa) {
        super(firstName, lastName, department, gpa);
    }

    public double withdrawScholarship() {
        if (this.gpa <= 3.5) {
            System.out.println(2200);
            return 2200;
        } else {
            System.out.println(2500);
            return 2500;
        }
    }
}
