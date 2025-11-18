package Day4.Collections;

import java.util.*;

//Collections framework program to create a list of strictly increasing elements
//What are Collections in Java? Collections in Java is a framework that provides an architecture to store and manipulate a group of objects.
//Why Collections? Collections can achieve all the operations that you perform on data such as searching, sorting, insertion, manipulation, deletion, etc.
//Types of Collections: List, Set, Queue, Deque, Map etc.

public class IncreasingList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (list.isEmpty() || x > list.get(list.size() - 1)) {
                list.add(x);
            }
        }
        System.out.println("List with strictly increasing elements:");
        System.out.println(list);
        sc.close();
    }
}
