
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Employee class
class Employee {

    private final String name;
    private final int age;
    private final double salary;

    public Employee(String name, int age, double salary) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty");
        }

        if (age <= 0) {
            throw new IllegalArgumentException("Invalid employee age");
        }

        if (salary < 0 || !Double.isFinite(salary)) {
            throw new IllegalArgumentException("Invalid salary");
        }

        this.name = name.trim();
        this.age = age;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Name: " + name +
               ", Age: " + age +
               ", Salary: " + salary;
    }
}

// Custom Comparator class
class EmployeeSalaryComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee e1, Employee e2) {

        // Descending order of salary
        int result = Double.compare(e2.getSalary(), e1.getSalary());

        // If salary is equal, sort by name
        if (result == 0) {
            return e1.getName().compareToIgnoreCase(e2.getName());
        }

        return result;
    }
}

// Employee management class
class EmployeeManager {

    private final List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {

        if (employee == null) {
            System.out.println("Cannot add a null employee");
            return;
        }

        employees.add(employee);
    }

    public void sortEmployeesBySalary() {

        if (employees.isEmpty()) {
            System.out.println("No employees available");
            return;
        }

        employees.sort(new EmployeeSalaryComparator());
    }

    public void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees available");
            return;
        }

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}

// Main class - keep this public class name as App
public class App {

    public static void main(String[] args) {

        EmployeeManager manager = new EmployeeManager();

        manager.addEmployee(new Employee("Abhinav", 21, 50000));
        manager.addEmployee(new Employee("Rahul", 24, 75000));
        manager.addEmployee(new Employee("Amit", 23, 60000));
        manager.addEmployee(new Employee("Priya", 25, 75000));
        manager.addEmployee(new Employee("Neha", 22, 45000));

        System.out.println("Before Sorting:");
        manager.displayEmployees();

        manager.sortEmployeesBySalary();

        System.out.println("\nAfter Sorting (Descending Salary):");
        manager.displayEmployees();
    }
}
