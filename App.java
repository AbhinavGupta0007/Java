
import java.util.Comparator;
import java.util.PriorityQueue;

// Class representing a customer
class Customer {

    private final String name;
    private final int priority;
    private final long arrivalOrder;

    public Customer(String name, int priority, long arrivalOrder) {
        this.name = name;
        this.priority = priority;
        this.arrivalOrder = arrivalOrder;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public long getArrivalOrder() {
        return arrivalOrder;
    }

    @Override
    public String toString() {
        return name + " (Priority: " + priority + ")";
    }
}

// Class responsible for managing customer support
class CustomerSupport {

    private final PriorityQueue<Customer> customerQueue; // It tells Java that this PriorityQueue will store only Customer objects.
    private long arrivalCounter = 0;

    // Constructor to initialize the customer support system
    public CustomerSupport() {

        // Lower priority number means higher priority
        customerQueue = new PriorityQueue<>(
            Comparator.comparingInt(Customer::getPriority)
                      .thenComparingLong(Customer::getArrivalOrder)
        );
        // The comparator first compares customers based on their priority. If two customers have the same priority, it then compares them based on their arrival order, ensuring that the one who arrived first is served first.
    }

    // Adding a customer to the queue
    public void addCustomer(String name, int priority) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid customer name.");
            return;
        }

        if (priority <= 0) {
            System.out.println("Invalid priority.");
            return;
        }

        Customer customer = new Customer(
            name.trim(), priority, arrivalCounter++
        );

        customerQueue.offer(customer); // The offer() method adds the customer to the priority queue, maintaining the order based on the defined comparator.

        System.out.println(customer.getName() + " added successfully.");
    }

    // Serving the highest-priority customer
    public void serveNextCustomer() {

        if (customerQueue.isEmpty()) {
            System.out.println("No customers waiting.");
            return;
        }

        Customer customer = customerQueue.poll(); // The poll() method retrieves and removes the head of the queue, which is the customer with the highest priority (lowest priority number). If the queue is empty, it returns null.

        System.out.println("Serving: " + customer);
    }

    // Displaying all waiting customers in priority order
    public void displayCustomers() {

        if (customerQueue.isEmpty()) {
            System.out.println("No customers in the queue.");
            return;
        }

        System.out.println("\nCustomers waiting:");

        // Copy the queue so the original queue remains unchanged
        PriorityQueue<Customer> tempQueue =
            new PriorityQueue<>(customerQueue);

        while (!tempQueue.isEmpty()) {
            System.out.println(tempQueue.poll());
        }
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        CustomerSupport support = new CustomerSupport();

        // Adding customers
        support.addCustomer("Rahul", 3);
        support.addCustomer("Abhinav", 1);
        support.addCustomer("Priya", 2);
        support.addCustomer("Aman", 1);

        // Testing edge cases
        support.addCustomer(null, 2);
        support.addCustomer("", 1);
        support.addCustomer("Rohit", 0);

        // Displaying customers
        support.displayCustomers();

        // Serving customers
        System.out.println("\n--- Customer Service ---");

        support.serveNextCustomer();
        support.serveNextCustomer();
        support.serveNextCustomer();
        support.serveNextCustomer();

        // Testing empty queue
        support.serveNextCustomer();
    }
}