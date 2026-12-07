
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

// Implementing Predicate interface
class StringLengthChecker implements Predicate<String> {

    @Override
    public boolean test(String name) {
        return name.length() > 5;
    }
}

public class App {

    public static void main(String[] args) {

        // Creating a list
        List<String> names = new ArrayList<>(
            Arrays.asList("Abhi", "Rahul", "Abhinav", "Amit", "Shubham")
        );

        // Creating object of implementation class
        Predicate<String> checkLength = new StringLengthChecker();

        // Checking if any name has length greater than 5
        boolean result = names.stream().anyMatch(checkLength);

        System.out.println("Is any name longer than 5 characters? " + result);
    }
}
