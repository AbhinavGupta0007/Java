
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

// StringProcessor class
class StringProcessor {

    public void processStrings(List<String> strings) {

        // First Consumer: Print the string
        Consumer<String> printString = str ->
                System.out.println("String: " + str);

        // Second Consumer: Print the length
        Consumer<String> printLength = str ->
                System.out.println("Length: " + str.length());

        // Chain both Consumers
        Consumer<String> combinedConsumer =
                printString.andThen(printLength);

        // Process each string
        strings.forEach(combinedConsumer);
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        List<String> strings = Arrays.asList(
                "Java",
                "Spring",
                "Python",
                "React"
        );

        StringProcessor processor = new StringProcessor();

        processor.processStrings(strings);
    }
}

