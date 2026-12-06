
import java.util.Comparator;
import java.util.PriorityQueue;

// Class representing a task
class Task {

    private final String taskName;
    private final int priority;

    public Task(String taskName, int priority) {
        this.taskName = taskName;
        this.priority = priority;
    }

    public String getTaskName() {
        return taskName;
    }

    public int getPriority() {
        return priority;
    }
}

// Class responsible for managing tasks
class TaskManager {

    // Smaller priority number means higher priority
    private final PriorityQueue<Task> tasks =
            new PriorityQueue<>(
                Comparator.comparingInt(Task::getPriority)
            );

    // Method to add a task
    public boolean addTask(String taskName, Integer priority) {

        if (taskName == null || taskName.trim().isEmpty()) {
            System.out.println("Invalid task name.");
            return false;
        }

        if (priority == null || priority < 1 || priority > 3) {
            System.out.println("Invalid priority. Use 1, 2 or 3.");
            return false;
        }

        tasks.offer(new Task(taskName.trim(), priority));
        return true;
    }

    // Method to process tasks according to priority
    public void processTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\nProcessing tasks:");

        while (!tasks.isEmpty()) {

            Task currentTask = tasks.poll();

            System.out.println(
                "Task: " + currentTask.getTaskName()
                + " | Priority: " + currentTask.getPriority()
            );
        }
    }

    // Method to display the number of pending tasks
    public int getTaskCount() {
        return tasks.size();
    }

    // Method to check whether tasks are available
    public boolean hasTasks() {
        return !tasks.isEmpty();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        // Adding tasks
        manager.addTask("Complete project", 3);
        manager.addTask("Fix production bug", 1);
        manager.addTask("Attend meeting", 2);
        manager.addTask("Resolve security issue", 1);
        manager.addTask("Write documentation", 3);

        // Testing invalid inputs
        manager.addTask(null, 1);
        manager.addTask("Invalid task", 5);
        manager.addTask("   ", 2);

        // Display total tasks
        System.out.println(
            "\nTotal pending tasks: " + manager.getTaskCount()
        );

        // Process tasks according to priority
        manager.processTasks();

        // Check whether tasks remain
        System.out.println(
            "\nAre tasks remaining? " + manager.hasTasks()
        );
    }
}
