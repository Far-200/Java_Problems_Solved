package Day1.Introduction;

import java.util.Scanner;

public class Newspaper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter w, x and y: ");

        int w = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();

        // int profit = (w * x) - (w * y) - 100;
        int profit = w * (x - y) - 100;
        System.out.println("Profit of agency: " + profit);

        sc.close();
    }
}
