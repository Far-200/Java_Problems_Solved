package Day2.Control_Statements;

import java.util.Scanner;

public class EncryptedMessage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the digit message: ");
        int message = sc.nextInt();

        int sum = 0;

        while (message > 0) {
            int digit = message % 10; // extract last digit
            message /= 10; // remove last digit

            // Check if digit is non-prime and less than 10
            if (digit < 2) {
                sum += digit; // 0 or 1 → non-prime
            } else if (digit != 2 && digit != 3 && digit != 5 && digit != 7) {
                sum += digit; // composite digits like 4,6,8,9
            }
        }

        System.out.println("The Encrypted Message is: " + sum);

        sc.close();
    }
}
