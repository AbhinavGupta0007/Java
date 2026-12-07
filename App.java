
import java.util.Random;
import java.util.function.Supplier;

// Implementing Supplier interface
class RandomNumberGenerator implements Supplier<Integer> {

    Random random = new Random();

    @Override
    public Integer get() {
        return random.nextInt(100) + 1;
    }
}

public class App {

    public static void main(String[] args) {

        // Creating Supplier object
        Supplier<Integer> supplier = new RandomNumberGenerator();

        // Generating 10 random numbers
        for (int i = 1; i <= 10; i++) {

            System.out.println(supplier.get());
        }
    }
}
