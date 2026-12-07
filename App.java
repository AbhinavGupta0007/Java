
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// ListProcessor class
class ListProcessor {

    public List<Integer> flattenList(List<List<Integer>> nestedList) {

        return nestedList.stream()

                // Convert each inner list into a stream
                .flatMap(List::stream)

                // Collect all elements into one list
                .collect(Collectors.toList());
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8)
        );

        ListProcessor processor = new ListProcessor();

        List<Integer> result = processor.flattenList(nestedList);

        System.out.println("Original nested list: " + nestedList);
        System.out.println("Flattened list: " + result);
    }
}
