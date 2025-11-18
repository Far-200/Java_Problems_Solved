package Day4.Exception_Handling;

import java.util.*;

public class DepositApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = 0;

        while (true) {
            System.out.println("Enter deposit amount:");
            String input = sc.nextLine();

            try {
                amount = Integer.parseInt(input);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }

        System.out.println("Deposit successfully: $" + amount + " has been added to your account.");
        sc.close();
    }
}
