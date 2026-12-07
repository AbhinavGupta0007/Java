
import java.util.ArrayList;
import java.util.List;

// NumberProcessor class
class NumberProcessor {

    public int calculateEvenSum(List<Integer> numbers) {

        return numbers.parallelStream()

                // Select only even numbers
                .filter(num -> num % 2 == 0)

                // Calculate their sum
                .mapToInt(Integer::intValue)
                .sum();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>();

        // Generate numbers from 1 to 1000000
        for (int i = 1; i <= 1000000; i++) {
            numbers.add(i);
        }

        NumberProcessor processor = new NumberProcessor();

        int result = processor.calculateEvenSum(numbers);

        System.out.println("Total numbers: " + numbers.size());
        System.out.println("Sum of even numbers: " + result);
    }
}
