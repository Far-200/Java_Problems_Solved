package Day1.Conditional_Statements;

import java.util.Scanner;

public class Stock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the old price and the current price: ");
        float oldPrice = sc.nextFloat();
        float currentPrice = sc.nextFloat();

        // percentage change
        float change = ((currentPrice - oldPrice) / oldPrice) * 100;

        System.out.println("Percentage Change: " + change);

        if (change > 10) {
            System.out.println("BUY");
        } else if (change >= -5 && change <= 5) {
            System.out.println("HOLD");
        } else {
            System.out.println("SELL");
        }

        sc.close();
    }
}
