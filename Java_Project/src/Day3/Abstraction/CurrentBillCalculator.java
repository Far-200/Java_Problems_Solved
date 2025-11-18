package Day3.Abstraction;

import java.util.Scanner;

abstract class CurrentBill {
    double watts;
    double hours;
    static final double COST_PER_UNIT = 1.5;

    CurrentBill(double watts, double hours) {
        this.watts = watts;
        this.hours = hours;
    }

    double units() {
        return (watts * hours) / 1000.0;
    }

    abstract double amount();
}

class Fan extends CurrentBill {
    Fan(double watts, double hours) {
        super(watts, hours);
    }

    @Override
    double amount() {
        return units() * COST_PER_UNIT;
    }
}

class Light extends CurrentBill {
    Light(double watts, double hours) {
        super(watts, hours);
    }

    @Override
    double amount() {
        return units() * COST_PER_UNIT;
    }
}

class TV extends CurrentBill {
    TV(double watts, double hours) {
        super(watts, hours);
    }

    @Override
    double amount() {
        return units() * COST_PER_UNIT;
    }
}

public class CurrentBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter watts and hours for Fan:");
        double fanWatts = sc.nextDouble();
        double fanHours = sc.nextDouble();

        System.out.println("Enter watts and hours for Light:");
        double lightWatts = sc.nextDouble();
        double lightHours = sc.nextDouble();

        System.out.println("Enter watts and hours for TV:");
        double tvWatts = sc.nextDouble();
        double tvHours = sc.nextDouble();

        CurrentBill fan = new Fan(fanWatts, fanHours);
        CurrentBill light = new Light(lightWatts, lightHours);
        CurrentBill tv = new TV(tvWatts, tvHours);

        double totalUnits = fan.units() + light.units() + tv.units();
        double totalBill = fan.amount() + light.amount() + tv.amount();

        System.out.println("Cost per Unit:");
        System.out.printf("%.2f\n", CurrentBill.COST_PER_UNIT);

        System.out.println("Total Units:");
        System.out.printf("%.2f\n", totalUnits);

        System.out.println("Total Current Bill:");
        System.out.printf("%.2f", totalBill);

        sc.close();
    }
}
