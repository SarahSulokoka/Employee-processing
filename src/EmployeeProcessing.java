import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private int age;
    private String department;
    private double salary;

    public Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return name + " (" + department + "), Age: " + age + ", Salary: " + salary;
    }
}

public class EmployeeProcessing {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 28, "HR", 55000),
                new Employee("Bob", 35, "IT", 72000),
                new Employee("Charlie", 40, "Finance", 80000),
                new Employee("Diana", 32, "IT", 68000),
                new Employee("Eve", 26, "Marketing", 50000)
        );

        Function<Employee, String> nameDeptFunction =
                e -> e.getName() + " - " + e.getDepartment();

        List<String> nameDeptList = employees.stream()
                .map(nameDeptFunction)
                .collect(Collectors.toList());

        System.out.println("Name and Department List:");
        nameDeptList.forEach(System.out::println);

        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
        System.out.println("\nAverage Salary: " + averageSalary);

        int ageThreshold = 30;
        List<String> filteredNameDept = employees.stream()
                .filter(e -> e.getAge() > ageThreshold)
                .map(nameDeptFunction)
                .collect(Collectors.toList());

        System.out.println("\nEmployees older than " + ageThreshold + ":");
        filteredNameDept.forEach(System.out::println);

        List<String> itDeptEmployees = employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .map(nameDeptFunction)
                .collect(Collectors.toList());

        System.out.println("\nIT Department Employees:");
        itDeptEmployees.forEach(System.out::println);

        Employee highestPaid = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);

        System.out.println("\nHighest Paid Employee:");
        System.out.println(highestPaid);
    }
}