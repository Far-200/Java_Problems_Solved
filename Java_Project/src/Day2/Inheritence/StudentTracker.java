package Day2.Inheritence;

//Homeowork Assignment

import java.util.Scanner;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Student extends Person {
    String university;

    Student(String name, int age, String university) {
        super(name, age);
        this.university = university;
    }
}

class Graduate extends Student {
    int graduationYear;

    Graduate(String name, int age, String university, int graduationYear) {
        super(name, age, university);
        this.graduationYear = graduationYear;
    }

    void display() {
        System.out.println("Graduate " + name + ", Age: " + age +
                ", University: " + university + ", Year: " + graduationYear);
    }
}

public class StudentTracker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int age = sc.nextInt();
        sc.nextLine(); // consume newline
        String university = sc.nextLine();
        int graduationYear = sc.nextInt();

        Graduate g = new Graduate(name, age, university, graduationYear);
        g.display();

        sc.close();
    }
}
