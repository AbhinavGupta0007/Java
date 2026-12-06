
import java.util.Map;
import java.util.TreeMap;

// Class responsible for managing student records
class StudentManager {

    // Encapsulation
    private final Map<Integer, String> students = new TreeMap<>();

    // Method to add a student
    public boolean addStudent(Integer studentId, String studentName) {

        // Validate student ID
        if (studentId == null || studentId <= 0) {
            return false;
        }

        // Validate student name
        if (studentName == null || studentName.trim().isEmpty()) {
            return false;
        }

        // Prevent duplicate student IDs
        if (students.containsKey(studentId)) {
            return false;
        }

        students.put(studentId, studentName.trim());
        return true;
    }

    // Method to display students in sorted order
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\nStudents sorted by ID:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {

            System.out.println(
                "ID: " + entry.getKey()
                + ", Name: " + entry.getValue()
            );
        }

        System.out.println("Total students: " + students.size());
    }

    // Method to search for a student
    public String findStudent(Integer studentId) {

        if (studentId == null || studentId <= 0) {
            return null;
        }

        return students.get(studentId);
    }

    // Method to return total students
    public int getStudentCount() {
        return students.size();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        // Adding students in unsorted order
        manager.addStudent(105, "Abhinav");
        manager.addStudent(102, "Rahul");
        manager.addStudent(104, "Aman");
        manager.addStudent(101, "Priya");
        manager.addStudent(103, "Rohan");

        // Testing duplicate student ID
        if (!manager.addStudent(102, "Karan")) {
            System.out.println("Duplicate student ID rejected.");
        }

        // Testing invalid inputs
        if (!manager.addStudent(null, "John")) {
            System.out.println("Invalid student ID.");
        }

        if (!manager.addStudent(106, "   ")) {
            System.out.println("Invalid student name.");
        }

        // Searching for a student
        System.out.println(
            "\nStudent with ID 104: "
            + manager.findStudent(104)
        );

        // Displaying sorted records
        manager.displayStudents();
    }
}
