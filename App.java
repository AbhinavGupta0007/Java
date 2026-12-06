
import java.util.LinkedList;
import java.util.List;

// Class responsible for managing the To-Do List
class TodoManager {

    // Encapsulation
    private final List<String> tasks = new LinkedList<>();

    // Method to add a new task
    public void addTask(String taskName) {

        // Handling null and empty task names
        if (taskName == null || taskName.trim().isEmpty()) {
            System.out.println("Invalid task name.");
            return;
        }

        tasks.add(taskName.trim());

        System.out.println("Task added: " + taskName.trim());
    }

    // Method to remove a completed task
    public void removeCompletedTask(String taskName) {

        // Handling invalid input
        if (taskName == null || taskName.trim().isEmpty()) {
            System.out.println("Invalid task name.");
            return;
        }

        // Removing the task
        boolean removed = tasks.remove(taskName.trim()); // The remove method returns true if the task was found and removed, otherwise false.

        if (removed) {
            System.out.println("Task completed and removed: " + taskName.trim());
        } else {
            System.out.println("Task not found: " + taskName.trim());
        }
    }

    // Method to display remaining tasks
    public void displayTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No pending tasks.");
            return;
        }

        System.out.println("\nRemaining Tasks:");

        int taskNumber = 1;

        for (String task : tasks) {
            System.out.println(taskNumber + ". " + task);
            taskNumber++;
        }

        System.out.println("Total pending tasks: " + tasks.size());
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        // Creating TodoManager object
        TodoManager todo = new TodoManager();

        // Adding tasks
        todo.addTask("Complete Java Collections");
        todo.addTask("Practice DSA");
        todo.addTask("Learn Spring Boot");
        todo.addTask("Revise SQL");

        // Testing edge cases
        todo.addTask(null);
        todo.addTask("");

        // Removing completed tasks
        System.out.println("\n--- Completing Tasks ---");

        todo.removeCompletedTask("Practice DSA");
        todo.removeCompletedTask("Learn Python");

        // Displaying remaining tasks
        todo.displayTasks();
    }
}
