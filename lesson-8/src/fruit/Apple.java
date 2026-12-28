package fruit;

public class Apple extends Fruit {
    public static double totalCost = 0.0;

    private String country;
    private double cost;

    public Apple(double weight, String country, double cost) {
        super.weight = weight;

        this.country = country;
        this.cost = cost;

        Fruit.totalCost += this.cost;
        Apple.totalCost += this.cost;
    }

    @Override
    public void printManufacturerInfo() {
        System.out.println("Made in " + this.country + ".");
    }

    @Override
    public double cost() {
        return this.cost * super.weight;
    }
}
