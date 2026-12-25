public class Vehicle {
    protected String name;

    public Vehicle(String name) {
        this.name = name;
    }

    public void print() {
        System.out.println("Vehicle " + name);
    }
}
