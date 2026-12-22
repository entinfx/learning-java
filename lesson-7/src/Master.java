public class Master extends Bachelor {
    public Master(String firstName, String lastName, String department, double gpa) {
        super(firstName, lastName, department, gpa);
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
