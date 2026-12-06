
class StringCompressor {

    public String compress(String input) {

        if (input == null || input.isEmpty()) {
            return input;
        }

        StringBuilder result = new StringBuilder();

        int count = 1;

        for (int i = 1; i < input.length(); i++) {

            if (input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } 
            else {
                result.append(input.charAt(i - 1));
                result.append(count);

                count = 1;
            }
        }

        // Handle the last character group
        result.append(input.charAt(input.length() - 1));
        result.append(count);

        return result.toString();
    }
}

public class App {

    public static void main(String[] args) {

        StringCompressor compressor = new StringCompressor();

        String input = "aaabbcccc";

        String output = compressor.compress(input);

        System.out.println("Original: " + input);
        System.out.println("Compressed: " + output);
    }
}
