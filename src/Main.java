import DTO.Address;
import DTO.MenuItem;
import DTO.OrderItem;
import DTO.User;
import orders.Order;
import orders.OrderService;

import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        // 1️⃣ Create User
        User user = new User("U1", "Dhanesh", "dhanesh@email.com", "9999999999");
        Address address = new Address("21 Street", "New York", "10001", "USA");
        user.addAddress(address);

        // 2️⃣ Create Menu Items
        MenuItem laptop = new MenuItem(1, "Laptop", 80000, true);
        MenuItem mouse = new MenuItem(2, "Mouse", 500, true);

        // 3️⃣ Create Order Items
        OrderItem item1 = new OrderItem(laptop, 1);
        OrderItem item2 = new OrderItem(mouse, 2);

        List<OrderItem> items = new ArrayList<>();
        items.add(item1);
        items.add(item2);

        // 4️⃣ Place Order
        OrderService orderService = new OrderService();
        Order order = orderService.placeOrder(user, items);

        // 5️⃣ Print Order Details
        System.out.println("Order Created Successfully!");

        System.out.println("Total Amount: " + order.getTotalAmount());
    }
}
