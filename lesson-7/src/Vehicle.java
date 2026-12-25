public class Vehicle {
    protected String name;

    public Vehicle(String name) {
        this.name = name;
    }

    public final void print() {
        System.out.println("Vehicle " + name);
    }
}
