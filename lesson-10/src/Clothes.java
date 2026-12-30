public abstract class Clothes {
    protected ClothingSize size;
    protected double price;
    protected String color;

    public Clothes(ClothingSize size, double price, String color) {
        this.size = size;
        this.price = price;
        this.color = color;
    }

    public ClothingSize getSize() {
        return this.size;
    }

    public double getPrice() {
        return this.price;
    }

    public String color() {
        return this.color;
    }
}
