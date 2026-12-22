package shop;

public class World {
    public Cart cart;
    public String lastErrorMessage;

    public World() {
        this.cart = new Cart();
        this.lastErrorMessage = null;
    }
}