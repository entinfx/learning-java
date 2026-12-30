public class Tie extends Clothes implements MenClothing {
    public Tie(ClothingSize size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        System.out.println("A man is being put on a " + this.color + " tie of size " + this.size.name() + ", priced " + this.getPrice());
    }
}
