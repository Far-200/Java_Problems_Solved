package Day4.Strings;

import java.util.*;

public class RomanToNumber {
    Map<Character, Integer> map = new HashMap<>();

    RomanToNumber() {
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
    }

    int convertToNumber(String roman) {
        int result = 0;
        int prev = 0;

        for (int i = roman.length() - 1; i >= 0; i--) {
            int curr = map.get(roman.charAt(i));
            if (curr < prev)
                result -= curr;
            else
                result += curr;
            prev = curr;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Roman numeral:");
        // Ignoring case sensitivity for user input
        String r = sc.next();

        RomanToNumber converter = new RomanToNumber();
        int value = converter.convertToNumber(r);

        System.out.println("Integer value: " + value);
        sc.close();
    }
}
