package Day2.Classes_Objects;

import java.util.Scanner;

class BankAccount {
    private String accountHolderName;
    private double balance;

    // Constructor
    public BankAccount(String accountHolderName, double initialBalance) {
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    // Getter for name
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Getter for balance (no setter → balance cannot be modified directly)
    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

public class BankManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Bank Account Management System ===");

        System.out.print("Enter account holder's name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double initialBalance = sc.nextDouble();

        System.out.print("Enter operation (deposit/withdraw): ");
        String operation = sc.next();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        // Create bank account
        BankAccount account = new BankAccount(name, initialBalance);

        // Perform operation
        if (operation.equalsIgnoreCase("deposit")) {
            account.deposit(amount);
        } else if (operation.equalsIgnoreCase("withdraw")) {
            account.withdraw(amount);
        }

        // Display result
        System.out.println("\n--- Transaction Complete ---");
        System.out.println("Account Holder: " + account.getAccountHolderName());
        System.out.println("Updated Balance: " + account.getBalance());

        sc.close();
    }
}
