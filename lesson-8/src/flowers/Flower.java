package flowers;

public class Flower {
    public static int count = 0;

    protected String country;
    protected int shelfLife;
    protected double price;

    public Flower(String country, int shelfLife, double price) {
        this.country = country;
        this.shelfLife = shelfLife;
        this.price = price;

        count++;
    }

    public double getPrice() {
        return this.price;
    }
}
