package Day3.Polymorphism;

import java.util.Scanner;

class Bank {
    double getInterestRate(String accountType, double amount) {
        double rate;
        if (accountType.equalsIgnoreCase("Savings")) {
            rate = 4.0;
        } else if (accountType.equalsIgnoreCase("FixedDeposit")) {
            rate = 6.0;
        } else if (accountType.equalsIgnoreCase("RecurringDeposit")) {
            rate = 5.0;
        } else {
            rate = 0.0;
        }
        return amount * rate / 100.0;
    }

    double getInterestRate(int accountCode, double amount) {
        double rate;
        if (accountCode == 1) {
            rate = 4.0;
        } else if (accountCode == 2) {
            rate = 6.0;
        } else if (accountCode == 3) {
            rate = 5.0;
        } else {
            rate = 0.0;
        }
        return amount * rate / 100.0;
    }

    double getInterestRate(double rate, double amount) {
        return amount * rate / 100.0;
    }
}

public class BankInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account type (Savings/FixedDeposit/RecurringDeposit):");
        String accountType = sc.nextLine();
        System.out.println("Enter amount:");
        double amount = sc.nextDouble();

        Bank bank = new Bank();
        double interest = bank.getInterestRate(accountType, amount);

        System.out.println("Interest calculated using account type:");
        System.out.println(interest);

        System.out.println("Total amount after interest: " + (amount + interest));
        sc.close();
    }
}
