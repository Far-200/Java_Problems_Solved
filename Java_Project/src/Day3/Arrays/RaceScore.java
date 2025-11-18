package Day3.Arrays;

import java.util.*;

public class RaceScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of participants:");
        int n = sc.nextInt();

        int[] speeds = new int[n];
        System.out.println("Enter the speeds of participants:");

        for (int i = 0; i < n; i++) {
            speeds[i] = sc.nextInt();
        }

        int[] result = new int[n];
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * speeds[i - 1];
        }

        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * speeds[i + 1];
        }

        for (int i = 0; i < n; i++) {
            result[i] = prefix[i] * suffix[i];
        }

        System.out.println("Score for each participant (product of others' speeds):");
        for (int x : result) {
            System.out.print(x + " ");
        }

        sc.close();
    }
}
