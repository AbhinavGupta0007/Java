
import java.util.ArrayDeque;
import java.util.Deque;

// Class responsible for browser history
class BrowserHistory {

    private final Deque<String> backHistory = new ArrayDeque<>();
    private final Deque<String> forwardHistory = new ArrayDeque<>();

    private String currentPage;

    // Visit a new website
    public boolean visitPage(String url) {

        if (url == null || url.trim().isEmpty()) {
            return false;
        }

        // Save current page before visiting a new one
        if (currentPage != null) {
            backHistory.push(currentPage); // Save the current page to back history , .push() adds the current page to the top of the back history stack.
        }

        currentPage = url.trim();

        // New navigation clears forward history
        forwardHistory.clear();

        System.out.println("Visited: " + currentPage);
        return true;
    }

    // Go to the previous page
    public boolean goBack() {

        if (backHistory.isEmpty()) {
            System.out.println("No previous page available.");
            return false;
        }

        // Save current page in forward history
        forwardHistory.push(currentPage); // Save the current page to forward history , .push() adds the current page to the top of the forward history stack.

        // Restore previous page
        currentPage = backHistory.pop(); // Restore the last visited page from back history , .pop() removes and returns the top element of the back history stack.

        System.out.println("Moved back to: " + currentPage);
        return true;
    }

    // Go to the next page
    public boolean goForward() {

        if (forwardHistory.isEmpty()) {
            System.out.println("No forward page available.");
            return false;
        }

        // Save current page in back history
        backHistory.push(currentPage);

        // Restore next page
        currentPage = forwardHistory.pop();

        System.out.println("Moved forward to: " + currentPage);
        return true;
    }

    // Display current page
    public void displayCurrentPage() {

        if (currentPage == null) {
            System.out.println("No page is currently open.");
            return;
        }

        System.out.println("Current page: " + currentPage);
    }

    // Display browser history
    public void displayHistory() {

        System.out.println("\nBack history: " + backHistory);
        System.out.println("Forward history: " + forwardHistory);

        displayCurrentPage();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        BrowserHistory browser = new BrowserHistory();

        // Visiting websites
        browser.visitPage("Google");
        browser.visitPage("YouTube");
        browser.visitPage("GitHub");
        browser.visitPage("Amazon");

        // Display current state
        browser.displayHistory();

        // Go back twice
        System.out.println("\n--- Going Back ---");

        browser.goBack(); // goBack() method is called to navigate to the previous page in the browser history.
        browser.goBack(); // goBack() method is called again to navigate to the previous page in the browser history.

        browser.displayHistory();

        // Go forward once
        System.out.println("\n--- Going Forward ---");

        browser.goForward(); // goForward() method is called to navigate to the next page in the browser history.

        browser.displayHistory(); // displayHistory() method is called to display the current state of the browser history, including back history, forward history, and the current page.

        // Test new navigation
        System.out.println("\n--- Visiting New Website ---");

        browser.visitPage("Netflix");

        browser.displayHistory();

        // Test edge cases
        System.out.println("\n--- Testing Edge Cases ---");

        browser.visitPage(null);
        browser.goForward(); // goForward() method is called to navigate to the next page in the browser history.
    }
}

