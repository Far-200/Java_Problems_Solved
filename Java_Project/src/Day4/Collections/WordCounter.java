package Day4.Collections;

import java.util.*;

public class WordCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String line = sc.nextLine();
        // Normalize the string: convert to lowercase and remove punctuation
        line = line.toLowerCase().replaceAll("[^a-z0-9\\s]", " ");
        // Can also use split function to split by whitespace
        String[] words = line.trim().split("\\s+");
        // Why not use List? Because we need to count occurrences efficiently
        // Using Map to store word counts
        Map<String, Integer> map = new HashMap<>();
        // This loop counts occurrences of each word
        for (String w : words) {
            if (w.isEmpty())
                continue;
            // If the word is already in the map, increment its count
            map.put(w, map.getOrDefault(w, 0) + 1);
        }

        System.out.println("Word occurrences:");
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }

        sc.close();
    }
}
