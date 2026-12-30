package printables;

public class Magazine implements Printable {
    private String title;

    public Magazine(String title) {
        this.title = title;
    }

    public static void printMagazines(Printable[] printables) {
        for (Printable printable : printables) {
            if (printable instanceof Magazine magazine) {
                System.out.println(magazine.title);
            }
        }
    }

    public void print() {
        System.out.println("Class 'printables.Magazine' implements interface 'printables.Printable'");
    }
}
