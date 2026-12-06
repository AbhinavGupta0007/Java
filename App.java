
import java.util.Scanner;

// Calculator class
class Calculator {

    public int divide(int numerator, int denominator) {
        return numerator / denominator;
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        try {

            System.out.print("Enter first number: ");
            int num1 = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter second number: ");
            int num2 = Integer.parseInt(scanner.nextLine());

            int result = calculator.divide(num1, num2);

            System.out.println("Division result: " + result);

        }
        catch (ArithmeticException e) {

            System.out.println("Error: Cannot divide by zero.");

        }
        catch (NumberFormatException e) {

            System.out.println("Invalid input! Please enter integers.");

        }
        finally {

            scanner.close();

            System.out.println("Program execution has ended.");

        }
    }
}
