package Day2.Classes_Objects;

import java.util.Scanner;

class Student {
    int rollno;
    int mark1, mark2, mark3;

    Student(int rollno, int mark1, int mark2, int mark3) {
        this.rollno = rollno;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int total() {
        return mark1 + mark2 + mark3;
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Student Marks Processing System ===");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] s = new Student[n];

        System.out.println("Enter rollno, mark1, mark2, mark3 for each student:");
        for (int i = 0; i < n; i++) {
            int roll = sc.nextInt();
            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();

            s[i] = new Student(roll, m1, m2, m3);
        }

        System.out.println("\n--- Total Marks of Each Student ---");
        for (Student st : s) {
            System.out.println(st.total());
        }

        // Variables to track highest marks in each subject
        int maxM1 = -1, maxM2 = -1, maxM3 = -1;
        int rollM1 = -1, rollM2 = -1, rollM3 = -1;

        // Variable to track highest total scorer
        int maxTotal = -1, rollTotal = -1;

        for (Student st : s) {
            // Subject 1
            if (st.mark1 > maxM1) {
                maxM1 = st.mark1;
                rollM1 = st.rollno;
            }

            // Subject 2
            if (st.mark2 > maxM2) {
                maxM2 = st.mark2;
                rollM2 = st.rollno;
            }

            // Subject 3
            if (st.mark3 > maxM3) {
                maxM3 = st.mark3;
                rollM3 = st.rollno;
            }

            // Total highest
            int total = st.total();
            if (total > maxTotal) {
                maxTotal = total;
                rollTotal = st.rollno;
            }
        }

        System.out.println("\n--- Highest Marks in Each Subject (RollNo Mark) ---");
        System.out.println(rollM1 + " " + maxM1);
        System.out.println(rollM2 + " " + maxM2);
        System.out.println(rollM3 + " " + maxM3);

        System.out.println("\n--- Student with Highest Total Marks ---");
        System.out.println(rollTotal + " " + maxTotal);

        sc.close();
    }
}
