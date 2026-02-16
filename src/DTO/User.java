package DTO;

import orders.Order;

import java.util.*;

public class User {

    private String userId;
    private String name;
    private String email;
    private String phone;

    private List<Address> addresses;
    private List<Order> orderHistory;

    public User(String userId, String name, String email, String phone) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.addresses = new ArrayList<>();
        this.orderHistory = new ArrayList<>();
    }

    public void addAddress(Address address) {
        addresses.add(address);
    }

    public List<Address> getAddresses() {
        return addresses;
    }

    public void addOrder(Order order) {
        orderHistory.add(order);
    }

    public List<Order> getOrderHistory() {
        return orderHistory;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }
}
