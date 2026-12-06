
import java.util.ArrayList;
import java.util.List;
import java.util.Spliterator;

// Class responsible for managing products
class ProductManager {

    // Encapsulation
    private final List<String> products = new ArrayList<>();

    // Method to add products
    public void addProduct(String productName) {

        if (productName == null || productName.trim().isEmpty()) {
            System.out.println("Invalid product name.");
            return;
        }

        products.add(productName.trim());
    }

    // Method to display products using Spliterator
    public void processProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        // Creating the original Spliterator , At this point, it represents the entire collection.
        Spliterator<String> firstPart = products.spliterator();

        // Splitting the original Spliterator
        Spliterator<String> secondPart = firstPart.trySplit(); 

        // What does trySplit() do?
        // It attempts to divide the elements represented by the original Spliterator into two parts.
        // It returns a new Spliterator representing one part and modifies the original Spliterator so it represents the remaining part.

        System.out.println("Processing first part:");

        firstPart.forEachRemaining(System.out::println); // The forEachRemaining() method processes all remaining elements in the Spliterator, applying the specified action (in this case, printing each product name).

        if (secondPart != null) { // Check if the second part is not null before processing it
            System.out.println("\nProcessing second part:");

            secondPart.forEachRemaining(System.out::println);
        }
    }

    // Method to return the number of products
    public int getProductCount() {
        return products.size();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        ProductManager manager = new ProductManager();

        // Adding products
        manager.addProduct("Laptop");
        manager.addProduct("Mobile");
        manager.addProduct("Keyboard");
        manager.addProduct("Mouse");
        manager.addProduct("Monitor");
        manager.addProduct("Headphones");

        // Testing edge cases
        manager.addProduct(null);
        manager.addProduct("");

        // Processing products
        manager.processProducts();

        System.out.println("\nTotal products: " + manager.getProductCount());
    }
}
