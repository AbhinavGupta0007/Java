
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Class responsible for managing numbers
class NumberManager {

    // Encapsulation
    private final List<Integer> numbers = new ArrayList<>();

    // Method to add a number
    public boolean addNumber(Integer number) {

        if (number == null) {
            return false;
        }

        numbers.add(number);
        return true;
    }

    // Method to remove all even numbers using Iterator
    public int removeEvenNumbers() {

        if (numbers.isEmpty()) {
            System.out.println("List is empty.");
            return 0;
        }

        Iterator<Integer> iterator = numbers.iterator();

        int removedCount = 0;

        while (iterator.hasNext()) {

            Integer number = iterator.next();

            if (number % 2 == 0) {

                iterator.remove();
                removedCount++;
            }
        }

        return removedCount;
    }

    // Method to display remaining numbers
    public void displayNumbers() {

        if (numbers.isEmpty()) {
            System.out.println("No numbers available.");
            return;
        }
        // java automatically converts an object to a String when we concatenate it with a String.
        System.out.println("Remaining numbers: " + numbers); // numbers.toString() is called implicitly here
    }

    // Method to return total numbers
    public int getNumberCount() {
        return numbers.size();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        NumberManager manager = new NumberManager();

        // Adding numbers
        int[] inputNumbers = {
            10, 15, 20, 25, 30, 35, 40, 45
        };

        for (int number : inputNumbers) {
            manager.addNumber(number);
        }

        // Display original list
        System.out.println("Original list:");
        manager.displayNumbers();

        // Remove even numbers
        int removedCount = manager.removeEvenNumbers();

        System.out.println("\nEven numbers removed: " + removedCount);

        // Display final list
        manager.displayNumbers();

        // Display remaining count
        System.out.println("Total remaining numbers: "
                + manager.getNumberCount());
    }
}
