package Day3.Abstraction;

import java.time.LocalDate;
import java.util.*;

interface MaintenanceCharge {
    double computeMaintenanceCharge(int years);
}

class Account {
    String name;
    String number;
    double balance;
    LocalDate startDate;

    Account(String name, String number, double balance, LocalDate startDate) {
        this.name = name;
        this.number = number;
        this.balance = balance;
        this.startDate = startDate;
    }
}

class SavingsAccount extends Account implements MaintenanceCharge {

    SavingsAccount(String name, String number, double balance, LocalDate startDate) {
        super(name, number, balance, startDate);
    }

    @Override
    public double computeMaintenanceCharge(int years) {
        double m = 50.0;
        return 2 * m * years + 50;
    }
}

class CurrentAccount extends Account implements MaintenanceCharge {

    CurrentAccount(String name, String number, double balance, LocalDate startDate) {
        super(name, number, balance, startDate);
    }

    @Override
    public double computeMaintenanceCharge(int years) {
        double m = 100.0;
        return m * years + 200;
    }
}

public class MaintenanceCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Account Type (Current Account / Savings Account):");
        String accountType = sc.nextLine();

        System.out.println("Enter number of years:");
        int years = sc.nextInt();

        LocalDate today = LocalDate.now();

        MaintenanceCharge account;

        if (accountType.equalsIgnoreCase("Current Account")) {
            account = new CurrentAccount("User", "1001", 0.0, today);
            System.out.println("Selected Account: Current Account");
        } else {
            account = new SavingsAccount("User", "2001", 0.0, today);
            System.out.println("Selected Account: Savings Account");
        }

        double charge = account.computeMaintenanceCharge(years);

        System.out.println("Start Date: " + today);
        System.out.println("Years Considered: " + years);
        System.out.println("Total Maintenance Charge: " + charge);

        sc.close();
    }
}
