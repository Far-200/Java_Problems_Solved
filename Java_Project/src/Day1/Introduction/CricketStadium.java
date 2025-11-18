package Day1.Introduction;

import java.util.Scanner;

public class CricketStadium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of the stadium: ");
        int length = sc.nextInt();
        System.out.println("Enter the breadth of the stadium: ");
        int breadth = sc.nextInt();

        int rope = 2 * (length + breadth); // perimeter
        int carpet = length * breadth; // area

        System.out.println("Rope: " + rope);
        System.out.println("Carpet: " + carpet);

        sc.close();
    }
}