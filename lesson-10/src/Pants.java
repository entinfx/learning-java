public class Pants extends Clothes implements MenClothing, WomenClothing {
    public Pants(ClothingSize size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        System.out.println("A man is being dressed in " + this.color + " pants of size " + this.size.name() + ", priced " + this.getPrice());
    }

    @Override
    public void dressWoman() {
        System.out.println("A woman is being dressed in " + this.color + " pants of size " + this.size.name() + ", priced " + this.getPrice());
    }
}
