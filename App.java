
import java.util.TreeSet;

// Class responsible for managing product prices
class ProductPriceManager {

    // Encapsulation
    private final TreeSet<Integer> productPrices = new TreeSet<>();

    // Method to add product price
    public boolean addPrice(Integer price) {

        // Validate price
        if (price == null || price <= 0) {
            return false;
        }

        // TreeSet automatically rejects duplicates
        return productPrices.add(price);
    }

    // Method to display all product prices
    public void displayPrices() {

        if (productPrices.isEmpty()) {
            System.out.println("No product prices available.");
            return;
        }

        System.out.println("\nProduct prices in ascending order:");

        for (Integer price : productPrices) {
            System.out.println(price);
        }

        System.out.println("Total unique prices: " + productPrices.size());
    }

    // Method to check whether a price exists
    public boolean containsPrice(Integer price) {

        if (price == null) {
            return false;
        }

        return productPrices.contains(price);
    }

    // Method to return the lowest price
    public Integer getLowestPrice() {

        if (productPrices.isEmpty()) {
            return null;
        }

        return productPrices.first();
    }

    // Method to return the highest price
    public Integer getHighestPrice() {

        if (productPrices.isEmpty()) {
            return null;
        }

        return productPrices.last();
    }

    // Method to return total unique prices
    public int getPriceCount() {
        return productPrices.size();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        ProductPriceManager manager = new ProductPriceManager();

        // Product prices
        int[] prices = {499, 199, 999, 299, 199, 599, 499};

        // Adding prices
        for (int price : prices) {

            boolean added = manager.addPrice(price);

            if (!added) {
                System.out.println(
                    "Duplicate or invalid price rejected: " + price
                );
            }
        }

        // Testing invalid inputs
        if (!manager.addPrice(null)) {
            System.out.println("Null price rejected.");
        }

        if (!manager.addPrice(-100)) {
            System.out.println("Negative price rejected.");
        }

        if (!manager.addPrice(0)) {
            System.out.println("Zero price rejected.");
        }

        // Display all sorted prices
        manager.displayPrices();

        // Display lowest and highest prices
        System.out.println("\nLowest price: " + manager.getLowestPrice());

        System.out.println("Highest price: " + manager.getHighestPrice());

        // Check whether a price exists
        System.out.println(
            "Is price 499 available? " + manager.containsPrice(499)
        );

        // Total number of unique prices
        System.out.println("Total prices: " + manager.getPriceCount());
    }
}
