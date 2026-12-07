
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Employee class
class Employee {

    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        // Creating employee objects
        List<Employee> employees = new ArrayList<>(
            Arrays.asList(
                new Employee("Abhinav", 60000),
                new Employee("Rahul", 45000),
                new Employee("Amit", 70000),
                new Employee("Shubham", 40000),
                new Employee("Vikas", 55000)
            )
        );

        // Filtering employees and collecting their names
        List<String> employeeNames = employees.stream()
                .filter(employee -> employee.getSalary() > 50000)
                .map(Employee::getName)
                .collect(Collectors.toList());

        // Printing the result
        System.out.println("Employees earning more than 50000:");
        System.out.println(employeeNames);
    }
}
