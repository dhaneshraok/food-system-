package orders;

import DTO.MenuItem;
import DTO.OrderItem;
import enums.PaymentStatus;
import payment.Payment;
import payment.PaymentService;
import payment.PaymentStrategy;
import payment.UPIPayment;
import restauratns.Restaurant;
import DTO.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {

    private final PaymentService paymentService;

    public OrderService() {
        this.paymentService = new PaymentService();
    }

    public Order placeOrder(int orderId, User user, Restaurant restaurant, Map<MenuItem,Integer> items, PaymentStrategy paymentStrategy){



        Order order = new Order(orderId,user,restaurant);

        for (Map.Entry<MenuItem, Integer> entry : items.entrySet()) {
            order.addItem(entry.getKey(), entry.getValue());
        }

        double total = order.calculateTotal();


        Payment payment = paymentService.processPayment(total,paymentStrategy);
        if (payment == null || payment.getStatus() != PaymentStatus.SUCCESS) {
            throw new RuntimeException("Payment Failed");
        }

        order.setPayment(payment);

        // 5. Confirm order
        order.confirm();

       return order;
    }

    public Order placeOrder(User user, List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order items cannot be empty");
        }

        Map<MenuItem, Integer> menuItems = new HashMap<>();
        for (OrderItem item : items) {
            if (!item.getMenuItem().isAvailable()) {
                throw new IllegalArgumentException("Item is not available: " + item.getMenuItem().getName());
            }
            menuItems.merge(item.getMenuItem(), item.getQuantity(), Integer::sum);
        }

        Restaurant defaultRestaurant = new Restaurant(1, "Demo Kitchen", "Default Address", new java.util.ArrayList<>(menuItems.keySet()));
        PaymentStrategy defaultPayment = new UPIPayment("demo@upi");

        int orderId = (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
        Order order = placeOrder(orderId, user, defaultRestaurant, menuItems, defaultPayment);
        user.addOrder(order);
        return order;
    }

}
