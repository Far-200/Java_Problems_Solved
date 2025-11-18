package Day2.Classes_Objects;

import java.util.Scanner;

class Professor {
    public int id;
    public String name;
    public int salary;

    // Default Constructor
    Professor() {
        id = 0;
        name = "";
        salary = 0;
    }

    Professor(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.println(id + " " + name + " " + salary);
    }
}

public class ProfessorManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of professors
        Professor[] prof = new Professor[n];

        // Read each professor's details
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int salary = sc.nextInt();

            prof[i] = new Professor(id, name, salary);
        }

        // Print only those with salary >= 20000
        for (int i = 0; i < n; i++) {
            if (prof[i].salary >= 20000) {
                prof[i].display();
            }
        }

        sc.close();
    }
}
