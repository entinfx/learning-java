public class Skirt extends Clothes implements WomenClothing {
    public Skirt(ClothingSize size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressWoman() {
        System.out.println("A woman is being dressed in a " + this.color + " skirt of size " + this.size.name() + ", priced " + this.getPrice());
    }
}
