package restauratns;

import DTO.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {

    private int restaurantId;
    private String name;
    private String address;
    private List<MenuItem> menuItems;

    public Restaurant(int restaurantId, String name, String address, List<MenuItem> menuItems) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.address = address;
        this.menuItems = menuItems != null ? new ArrayList<>(menuItems) : new ArrayList<>();
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

}
