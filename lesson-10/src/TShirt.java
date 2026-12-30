public class TShirt extends Clothes implements MenClothing, WomenClothing {
    public TShirt(ClothingSize size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        System.out.println("A man is being dressed in a " + this.color + " t-shirt of size " + this.size.name() + ", priced " + this.getPrice());
    }

    @Override
    public void dressWoman() {
        System.out.println("A woman is being dressed in a " + this.color + " t-shirt of size " + this.size.name() + ", priced " + this.getPrice());
    }
}
