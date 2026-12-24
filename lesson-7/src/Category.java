public class Category {
    private String name;
    private Product[] products;

    public Category(String name, Product... products) {
        this.name = name;
        this.products = products;
    }

    public void printProducts() {
        System.out.println("Category " + name + " has products:");

        for (Product product : this.products) {
            System.out.println(product.toString());
        }
    }
}
