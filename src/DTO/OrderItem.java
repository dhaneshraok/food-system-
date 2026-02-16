package DTO;

public class OrderItem {

    private MenuItem menuItem;
    private int quantity;
    private double priceAtPurchase;

    public OrderItem(MenuItem menuItem, int quantity) {

        if (menuItem == null)
            throw new IllegalArgumentException("MenuItem cannot be null");

        if (quantity <= 0)
            throw new IllegalArgumentException("Quantity must be greater than zero");

        this.menuItem = menuItem;
        this.quantity = quantity;

        // snapshot price at time of ordering
        this.priceAtPurchase = menuItem.getPrice();
    }

    public double getTotalPrice() {
        return priceAtPurchase * quantity;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPriceAtPurchase() {
        return priceAtPurchase;
    }
}
