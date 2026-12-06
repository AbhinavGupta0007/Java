
import java.util.HashMap;
import java.util.Map;

// Class responsible for managing student grades
class StudentGradeManager {

    // Encapsulation
    private final Map<String, Integer> studentGrades = new HashMap<>();

    // Method to add a student and grade
    public boolean addStudent(String studentName, Integer grade) {

        // Validate student name
        if (studentName == null || studentName.trim().isEmpty()) {
            return false;
        }

        // Validate grade
        if (grade == null || grade < 0 || grade > 100) {
            return false;
        }

        studentGrades.put(studentName.trim(), grade);
        return true;
    }

    // Method to retrieve a student's grade
    public Integer getGrade(String studentName) {

        if (studentName == null || studentName.trim().isEmpty()) {
            return null;
        }

        return studentGrades.get(studentName.trim());
    }

    // Method to display all students and grades
    public void displayAllGrades() {

        if (studentGrades.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\nStudent Grades:");

        for (Map.Entry<String, Integer> entry : studentGrades.entrySet()) {

            System.out.println(
                "Student: " + entry.getKey()
                + ", Grade: " + entry.getValue()
            );
        }

        System.out.println("Total students: " + studentGrades.size());
    }

    // Method to check whether a student exists
    public boolean containsStudent(String studentName) {

        if (studentName == null || studentName.trim().isEmpty()) {
            return false;
        }

        return studentGrades.containsKey(studentName.trim());
    }

    // Method to return total student count
    public int getStudentCount() {
        return studentGrades.size();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        StudentGradeManager manager = new StudentGradeManager();

        // Adding students and their grades
        manager.addStudent("Abhinav", 90);
        manager.addStudent("Rahul", 85);
        manager.addStudent("Priya", 95);
        manager.addStudent("Aman", 88);

        // Testing duplicate student name
        manager.addStudent("Abhinav", 92);

        // Testing invalid inputs
        if (!manager.addStudent(null, 80)) {
            System.out.println("Invalid student name.");
        }

        if (!manager.addStudent("Rohan", 105)) {
            System.out.println("Invalid grade.");
        }

        if (!manager.addStudent("   ", 75)) {
            System.out.println("Empty student name rejected.");
        }

        // Retrieving an individual student's grade
        System.out.println(
            "\nAbhinav's grade: " + manager.getGrade("Abhinav")
        );

        // Checking whether a student exists
        System.out.println(
            "Is Priya registered? " + manager.containsStudent("Priya")
        );

        // Displaying all student grades
        manager.displayAllGrades();
    }
}
