package Day2.Inheritence;

// OOPS deals with creating classes and objects.
// Encapsulation is implemented using getters and setters.
// Data hiding is achieved by making variables private.
// Abstraction is achieved because the user interacts only through methods.
//
// NOTE: A *default constructor* is a constructor with no parameters.
// Java creates a default constructor automatically if you DO NOT write any constructor.
// But since we created a parameterized constructor, Java will NOT provide a default one now.

import java.util.Scanner;

class Employee {
    private String name; // private → data hiding
    private double salary; // private → can be changed only through setter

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

    public void setSalary(double newSalary) {
        this.salary = newSalary;
    }
}

public class EmployeeData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Employee Data Update System ===");
        System.out.print("Enter employee name: ");
        String name = sc.nextLine();

        System.out.print("Enter current salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter updated salary: ");
        double newSalary = sc.nextDouble();

        Employee emp = new Employee(name, salary);
        System.out.println("\nUpdating salary securely using setter method...");
        emp.setSalary(newSalary);

        System.out.println("\n--- Updated Employee Details ---");
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Updated Salary: " + emp.getSalary());

        sc.close();
    }
}
