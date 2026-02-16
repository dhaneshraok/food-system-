package delivery;

import orders.Order;

public class DeliveryPartner {
    private int partnerId;
    private String name;
    private boolean available = true;
    private Order currentOrder;

    public boolean isAvailable() {
        return available;
    }

    public void assignOrder(Order order) {
        this.currentOrder = order;
        this.available = false;
    }

    public void completeDelivery() {
        this.available = true;
        this.currentOrder = null;
    }
}
