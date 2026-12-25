public class Bicycle extends Vehicle {
    private int gearsCount;

    public Bicycle(String name, int gearsCount) {
        super(name);

        this.gearsCount = gearsCount;
    }

    @Override
    public void print() {
        super.print();

        System.out.println("Gears count: " + this.gearsCount);
    }
}
