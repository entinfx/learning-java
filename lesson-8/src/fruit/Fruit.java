package fruit;

public abstract class Fruit {
    public static double totalCost = 0.0;

    protected double weight;

    public abstract double cost();

    public void printManufacturerInfo() {
        System.out.println("Made in Europe.");
    }

    public double getWeight() {
        return this.weight;
    }

}
