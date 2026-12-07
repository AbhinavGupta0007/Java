
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Separate class for filtering
class NumberFilter {

    public List<Integer> filterEvenNumbers(List<Integer> numbers) {

        // Handle null or empty list
        if (numbers == null || numbers.isEmpty()) {
            return Collections.emptyList();
        }

        // Define a reusable condition
        Predicate<Integer> isEven =
                number -> number != null && number % 2 == 0;

        // Filter and return even numbers
        return numbers.stream()
                      .filter(isEven)
                      .collect(Collectors.toList());
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                10, 15, 20, 25, 30, 35, 40, -4, -3, null
        );

        NumberFilter filter = new NumberFilter();

        List<Integer> evenNumbers =
                filter.filterEvenNumbers(numbers);

        System.out.println("Original List: " + numbers);
        System.out.println("Even Numbers: " + evenNumbers);
    }
}
