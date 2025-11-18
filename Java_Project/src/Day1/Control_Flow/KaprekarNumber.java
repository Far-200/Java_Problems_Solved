package Day1.Control_Flow;

//Medium Level Question in Interview Preparation

import java.util.Scanner;

public class KaprekarNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int sq = n * n;
        int digits = 0;
        int temp = n;

        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        int right = sq % (int) Math.pow(10, digits);
        int left = sq / (int) Math.pow(10, digits);

        if (right != 0 && left + right == n) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }
}
