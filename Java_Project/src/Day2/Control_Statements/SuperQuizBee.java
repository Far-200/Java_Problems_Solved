package Day2.Control_Statements;

import java.util.*;

//Super Quiz Bee problem to generate some numbers, if the number is less than 10, print output as invalid input
public class SuperQuizBee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        if (num < 10) {
            System.out.println("Invalid Input");
            sc.close();
            return;
        } else {
            // Extract the first and last digit then add and modulo them and give the sum

            int lastDigit = num % 10;
            int firstDigit = num;
            while (firstDigit >= 10) {
                firstDigit /= 10; // Division shorthand operator
            }
            int sum = firstDigit - lastDigit;
            int diff = Math.abs(sum);
            System.out.println("The Number is: " + diff);
        }
        sc.close();
    }
}
