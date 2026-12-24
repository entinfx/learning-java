public class Cart {
    private Product[] purchasedProducts;

    public Cart(Product... purchasedProducts) {
        this.purchasedProducts = purchasedProducts;
    }

    public void printProducts() {
        for (Product product : this.purchasedProducts) {
            System.out.println(product.toString());
        }
    }
}
