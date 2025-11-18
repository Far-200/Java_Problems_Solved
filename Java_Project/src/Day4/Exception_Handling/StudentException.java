package Day4.Exception_Handling;

//What's an exception? An exception is an event that occurs during the execution of a program that disrupts the normal flow of instructions.
//Checked exceptions are checked at compile-time while unchecked exceptions are checked at runtime.
//Example of checked exceptions are IOException, SQLException etc.
//Example of unchecked exceptions are ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException etc.
//Simple Examples: 
//Why we need Exception? --> To overcome the abnormal termination of a program.
//or
//To handle the exception and continue the normal flow of the program.

import java.util.*;

class AgeNotWithinRangeException extends Exception {
    AgeNotWithinRangeException(String msg) {
        super(msg);
    }
}

class NameNotValidException extends Exception {
    NameNotValidException(String msg) {
        super(msg);
    }
}

class Student {
    int roll;
    String name;
    int age;
    String course;

    Student(int roll, String name, int age, String course)
            throws AgeNotWithinRangeException, NameNotValidException {

        if (age < 15 || age > 21)
            throw new AgeNotWithinRangeException("Age not within range");

        if (!name.matches("[A-Za-z]+"))
            throw new NameNotValidException("Name not valid");

        this.roll = roll;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public String toString() {
        return roll + " " + name + " " + age + " " + course;
    }
}

public class StudentException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int roll = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int age = sc.nextInt();
        sc.nextLine();
        String course = sc.nextLine();

        try {
            Student s = new Student(roll, name, age, course);
            System.out.println(s);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
