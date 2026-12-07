
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

// NumberFilter class
class NumberFilter {

    public List<Integer> filterNumbers(List<Integer> numbers) {

        Predicate<Integer> greaterThan10 = num -> num > 10;

        Predicate<Integer> divisibleBy3 = num -> num % 3 == 0;

        // Combine both conditions
        Predicate<Integer> combinedPredicate =
                greaterThan10.and(divisibleBy3);

        return numbers.stream()
                .filter(combinedPredicate)
                .toList();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(3, 9, 12, 15, 18, 20, 21, 24, 30);

        NumberFilter filter = new NumberFilter();

        List<Integer> result = filter.filterNumbers(numbers);

        System.out.println("Original numbers: " + numbers);
        System.out.println("Filtered numbers: " + result);
    }
}
