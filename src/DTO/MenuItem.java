package DTO;

public class MenuItem {

    private int itemId;
    private String name;
    private double price;
    private boolean available;

    public MenuItem(int itemId, String name, double price, boolean available) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.available = available;
    }

    public int getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailability(boolean available) {
        this.available = available;
    }
}
