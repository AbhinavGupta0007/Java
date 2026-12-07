
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

// Implementing Function interface
class UppercaseTransformer implements Function<String, String> {

    @Override
    public String apply(String name) {
        return name.toUpperCase();
    }
}

public class App {

    public static void main(String[] args) {

        // Creating a list of lowercase strings
        List<String> names = new ArrayList<>(
            Arrays.asList("abhinav", "rahul", "amit", "shubham")
        );

        // Creating Function object
        Function<String, String> transformer = new UppercaseTransformer();

        // Creating a new list to store uppercase strings
        List<String> upperCaseNames = new ArrayList<>();

        // Transforming each string
        for (String name : names) {

            upperCaseNames.add(transformer.apply(name));
        }

        // Printing original and transformed lists
        System.out.println("Original names: " + names);
        System.out.println("Uppercase names: " + upperCaseNames);
    }
}
