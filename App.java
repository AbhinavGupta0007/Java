
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class App {

    public static void main(String[] args) {

        // Create a list of integers
        List<Integer> numbers = Arrays.asList(
            10, 15, 20, 25, 30, 35, 40
        );

        // Filter even numbers using Lambda Expression
        List<Integer> evenNumbers = new ArrayList<>();

        numbers.forEach(num -> {
            if (num % 2 == 0) {
                evenNumbers.add(num);
            }
        });

        // Print the filtered list
        System.out.println("Original List: " + numbers);
        System.out.println("Even Numbers: " + evenNumbers);
    }
}

