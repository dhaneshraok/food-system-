package orders;

import DTO.*;
import delivery.DeliveryPartner;
import enums.OrderStatus;
import payment.Payment;
import restauratns.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private  int orderId;
    private User user;
    private Restaurant restaurant;
    private  List<OrderItem> items;

    private OrderStatus status;
    private Payment payment;
    private DeliveryPartner deliveryPartner;
    private  double totalAmount;
    private long createdTime;


    public Order(int orderId, User user, Restaurant restaurant){
        this.orderId=orderId;
        this.user = user;
        this.restaurant=restaurant;
        this.items = new ArrayList<>();
        this.status = OrderStatus.CREATED;
        this.createdTime = System.currentTimeMillis();
    }


    // Add Items
    public void addItem(MenuItem menuItem, int quantity){
        if(status!= OrderStatus.CREATED){
            throw new IllegalStateException("Cannot modify order after confirmation");
        }

        items.add(new OrderItem(menuItem,quantity));
    }

    //calculate total
    public double calculateTotal(){
        totalAmount=0;
        for(OrderItem item:items){
            totalAmount += item.getTotalPrice();
        }
        return totalAmount;
    }


    // attach payment
public void setPayment(Payment payment){
        this.payment=payment;
}


public void confirm(){
        if(status!= OrderStatus.CREATED){
            throw new IllegalStateException("Invalid state transition");

        }
        status= OrderStatus.CONFIRMED;
}
    public void markPreparing() {
        if (status != OrderStatus.CONFIRMED) {
            throw new IllegalStateException("Invalid state transition");
        }
        status = OrderStatus.PREPARING;
    }

    public void markOutForDelivery(DeliveryPartner partner) {
        if (status != OrderStatus.PREPARING) {
            throw new IllegalStateException("Invalid state transition");
        }
        this.deliveryPartner = partner;
        status = OrderStatus.OUT_FOR_DELIVERY;
    }
    public void markDelivered() {
        if (status != OrderStatus.OUT_FOR_DELIVERY) {
            throw new IllegalStateException("Invalid state transition");
        }
        status = OrderStatus.DELIVERED;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

}
