package Day4.Strings;
//program to reverse a string by splitting it in the middle and reversing both halves then combining them

import java.util.*;

public class Stringreversal {
    String str;

    Stringreversal(String s) {
        str = s;
    }

    String reverseString() {
        int len = str.length();
        int mid = len / 2;

        String firstHalf = str.substring(0, mid);
        String secondHalf = str.substring(mid, len);

        String reversedFirstHalf = new StringBuilder(firstHalf).reverse().toString();
        String reversedSecondHalf = new StringBuilder(secondHalf).reverse().toString();

        return reversedFirstHalf + reversedSecondHalf;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string to reverse:");
        String inputStr = sc.nextLine();

        Stringreversal stringReversal = new Stringreversal(inputStr);
        String result = stringReversal.reverseString();

        System.out.println("Reversed string: " + result);
        sc.close();
    }
}
