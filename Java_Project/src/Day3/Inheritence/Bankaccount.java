package Day3.Inheritence;

import java.util.Scanner;

//Access Specifiers
//Default, Public, Private, Protected
//Default: only within package, not even in subclasses
//Public: everywhere
//Protected; within Package, Class and Subclasses
//Private: within class only

class Account {
    int accountId;
    String holderName;
    double balance;

    Account(int accountId, String holderName, double balance) {

        if (accountId >= 100 && accountId <= 999) {
            this.accountId = accountId;
        } else {
            this.accountId = -1;
        }

        this.holderName = holderName;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    void printAccountDetails() {
        System.out.print("Account Details: ");
        System.out.println(accountId + " " + holderName + " " + balance);
    }

    double credit(double amount) {
        balance += amount;
        return balance;
    }

    void setAccountBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
        System.out.println(this.balance);
    }
}

class VIPAccount extends Account {

    VIPAccount(int accountId, String holderName, double balance) {
        super(accountId, holderName, balance);
    }

    @Override
    void setAccountBalance(double balance) {
        if (balance < -10000) {
            this.balance = -10000;
        } else {
            this.balance = balance;
        }
        System.out.println(this.balance);
    }
}

public class Bankaccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account details:");
        System.out.println("Account ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Holder Name:");
        String name = sc.nextLine();
        System.out.println("Initial Balance, Credit Amount, Negative Balance:");
        double initialBalance = sc.nextDouble();
        double creditAmount = sc.nextDouble();
        double negativeBalance = sc.nextDouble();

        Account acc = new Account(id, name, initialBalance);
        VIPAccount vip = new VIPAccount(id, name, initialBalance);

        acc.printAccountDetails();

        double newBal = acc.credit(creditAmount);
        System.out.println(newBal);

        acc.setAccountBalance(negativeBalance);
        vip.setAccountBalance(negativeBalance);
        System.out.println("VIP Account Balance cannot be less than -10000.");
        sc.close();
    }
}
