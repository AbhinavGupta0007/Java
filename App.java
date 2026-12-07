
import java.util.*;
import java.util.stream.Collectors;

// Order class
class Order {
    private int orderId;
    private String status;

    public Order(int orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId + ", Status: " + status;
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        // Creating list of orders
        List<Order> orders = new ArrayList<>();

        orders.add(new Order(105, "COMPLETED"));
        orders.add(new Order(102, "CANCELLED"));
        orders.add(new Order(104, "PENDING"));
        orders.add(new Order(101, "COMPLETED"));
        orders.add(new Order(103, "CANCELLED"));

        // Data processing pipeline
        List<Integer> result = orders.stream()

                // 1. Filter cancelled orders
                .filter(order -> !order.getStatus().equalsIgnoreCase("CANCELLED"))

                // 2. Map orders to their IDs
                .map(Order::getOrderId)

                // 3. Sort order IDs
                .sorted()

                // 4. Collect into a new List
                .collect(Collectors.toList());

        // Display result
        System.out.println("Processed Order IDs: " + result);
    }
}
