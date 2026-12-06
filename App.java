
import java.util.LinkedHashSet;
import java.util.Set;

// Class responsible for managing books
class BookManager {

    // Encapsulation
    private final Set<String> books = new LinkedHashSet<>();

    // Method to add a book
    public boolean addBook(String bookTitle) {

        if (bookTitle == null || bookTitle.trim().isEmpty()) {
            return false;
        }

        // LinkedHashSet automatically prevents duplicates
        return books.add(bookTitle.trim());
    }

    // Method to display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\nBooks in insertion order:");

        int bookNumber = 1;

        for (String book : books) {
            System.out.println(bookNumber + ". " + book);
            bookNumber++;
        }

        System.out.println("Total unique books: " + books.size());
    }

    // Method to check whether a book exists
    public boolean containsBook(String bookTitle) {

        if (bookTitle == null || bookTitle.trim().isEmpty()) {
            return false;
        }

        return books.contains(bookTitle.trim());
    }

    // Method to return total unique books
    public int getBookCount() {
        return books.size();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        BookManager manager = new BookManager();

        // Adding books
        String[] bookTitles = {
            "Java Programming",
            "Effective Java",
            "Clean Code",
            "Python Basics",
            "Java Programming",
            "Data Structures"
        };

        for (String title : bookTitles) {

            if (manager.addBook(title)) {
                System.out.println("Added: " + title);
            } else {
                System.out.println("Duplicate or invalid book: " + title);
            }
        }

        // Testing edge cases
        if (!manager.addBook(null)) {
            System.out.println("Null book title rejected.");
        }

        if (!manager.addBook("   ")) {
            System.out.println("Empty book title rejected.");
        }

        // Checking whether a book exists
        System.out.println(
            "\nIs Clean Code available? "
            + manager.containsBook("Clean Code")
        );

        // Displaying books
        manager.displayBooks();
    }
}
