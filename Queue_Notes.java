import java.util.*;

public class Queue_Notes {
    public static void main(String[] args) {

        Queue<String> q1 = new ArrayDeque<>();
        // Queue<String> q2 = new ArrayDeque<>(List.of("Anshh_Add", "Anshh_2", "Anshh_3"));

        // q1.push("Anshh_Push"); // Invalid
        q1.add("Anshh_Add");                                    // Push
        // System.out.println(q1.element());                    // Peek
        // System.out.println(q1.remove());                     // Pop

        q1.addAll(List.of("Anshh_2", "Anshh_3"));
        // q1.clear();
        // System.out.println(q1.contains("Anshh_Add"));
        // System.out.println(q1.peek()); // Front Element
        // System.out.println(q1.containsAll(q2));
        // System.out.println(q1.equals(q2)); // False
        // System.out.println(q1 == q2); // False
        // System.out.println(q1.hashCode()+" | "+q2.hashCode());
        // System.out.println(q1.isEmpty()); // False
        // System.out.println(q1.offer("If strings add return true else false")); //
        // true everytime if string
        System.out.println(q1.size());
        // System.out.println(q1.toArray()); // Exception java.lang/*  */

        System.out.println(q1);

    }
}
