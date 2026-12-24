public class User {
    private String username;
    private String passwordHash;
    private Cart cart;

    public User(String username, String passwordHash, Cart cart) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.cart = cart;
    }

    public void printPurchases() {
        System.out.println("User " + username + " has products in cart:");
        cart.printProducts();
    }
}
