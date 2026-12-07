
import java.util.Arrays;
import java.util.List;

// NumberProcessor class
class NumberProcessor {

    public int calculateSumOfSquares(List<Integer> numbers) {

        return numbers.stream()

                // Square each number
                .map(num -> num * num)

                // Calculate sum of squares
                .reduce(0, (a, b) -> a + b);
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        NumberProcessor processor = new NumberProcessor();

        int result = processor.calculateSumOfSquares(numbers);

        System.out.println("Original numbers: " + numbers);
        System.out.println("Sum of squares: " + result);
    }
}
