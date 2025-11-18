package Day1.Introduction;

import java.util.Scanner;

public class Narnia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the tree number: ");
        int tree = sc.nextInt();

        int num1 = tree / 10;
        int num2 = tree % 10;

        int sum = num1 + num2;
        System.out.println("Tree to home: " + sum);
        sc.close();
    }
}
