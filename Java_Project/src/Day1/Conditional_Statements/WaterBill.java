package Day1.Conditional_Statements;

import java.util.Scanner;

public class WaterBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total litres consumed: ");
        int litres = sc.nextInt();

        double bill = 0;

        if (litres <= 100) {
            bill = litres * 2;
        } else if (litres <= 500) {
            bill = (100 * 2) + (litres - 100) * 1.5;
        } else {
            bill = (100 * 2) + (400 * 1.5) + (litres - 500) * 1;
        }

        System.out.println("Total Water Bill: Rs " + bill);

        sc.close();
    }
}
