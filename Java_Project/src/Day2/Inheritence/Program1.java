package Day2.Inheritence;

import java.util.Scanner;

// Base class
class Employee {
    int empId;
    float salary;

    // Base class constructor
    Employee(int empId, float salary) {
        this.empId = empId;
        this.salary = salary;
    }
}

// Subclass
class EmpLevel extends Employee {
    int level;

    // Constructor chaining using super
    EmpLevel(int empId, float salary) {
        super(empId, salary); // calling base class constructor

        // Determine level
        if (salary > 1000) {
            level = 1;
        } else {
            level = 2;
        }
    }

    // Display method
    void display() {
        System.out.println(empId);
        System.out.println(salary);
        System.out.println(level);
    }
}

public class Program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int empId = sc.nextInt();
        float salary = sc.nextFloat();

        // Create object of EmpLevel
        EmpLevel emp = new EmpLevel(empId, salary);

        // Print output
        emp.display();

        sc.close();
    }
}
