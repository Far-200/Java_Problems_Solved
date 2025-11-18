package Day1.Conditional_Statements;

import java.util.Scanner;

public class StairsOrElevator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N (number of floors), V1 (stairs speed), V2 (elevator speed): ");
        int N = sc.nextInt();
        int V1 = sc.nextInt();
        int V2 = sc.nextInt();

        double timeStairs = (Math.sqrt(2) * N) / V1; // Time via stairs
        double timeElevator = (2.0 * N) / V2; // Time via elevator (up + down)

        System.out.printf("Time using stairs: %.3f seconds\n", timeStairs);
        System.out.printf("Time using elevator: %.3f seconds\n", timeElevator);

        System.out.print("Recommended: ");

        if (timeElevator < timeStairs) {
            System.out.println("Elevator");
        } else {
            System.out.println("Stairs");
        }

        sc.close();
    }
}
