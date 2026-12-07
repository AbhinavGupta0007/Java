
import java.util.Optional;

// Utility class
class StringHandler {

    public String getStringOrDefault(String input) {

        Optional<String> optional = Optional.ofNullable(input);

        return optional.orElse("Default String");
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        StringHandler handler = new StringHandler();

        // Case 1: Input is not null
        String name1 = "Abhinav";

        // Case 2: Input is null
        String name2 = null;

        System.out.println("Result 1: " +
                handler.getStringOrDefault(name1));

        System.out.println("Result 2: " +
                handler.getStringOrDefault(name2));
    }
}
