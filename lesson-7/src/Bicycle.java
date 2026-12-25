public class Bicycle extends Vehicle {
    private int gearsCount;

    public Bicycle(String name, int gearsCount) {
        super(name);

        this.gearsCount = gearsCount;
    }

    // Can no longer override since superclass' implementation is final.
//    @Override
//    public void print() {
//        super.print();
//
//        System.out.println("Gears count: " + this.gearsCount);
//    }
}
