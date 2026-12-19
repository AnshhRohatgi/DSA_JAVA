import java.util.*;

public class Tree_Set {
    public static void main(String[] args) {
        
        TreeSet<Integer> set = new TreeSet<>();
        // ^NavigableSet<Integer> set = new TreeSet<>();
        // ^SortedSet<Integer> set = new TreeSet<>();

        
        // *Set -> SortedSet -> NavigableSet -> TreeSet O(log N)
        
        set.addAll(List.of(10,20,30,40,50));
        set.addAll(List.of(100,200,300,400,555));

        // *Methods from SortedSet ->
        // System.out.println(set.first());
        // System.out.println(set.last());
        // System.out.println(set.headSet(50));
        // System.out.println(set.tailSet(10));
        // System.out.println(set.subSet(10, 500)); //(Inclusive, Exclusive);

        // *Methods from NavigableSet ->
        // System.out.println(set.lower(80)); //50
        // System.out.println(set.floor(50)); //50
        // System.out.println(set.higher(500)); // 555
        // System.out.println(set.ceiling(40)); // 40
        // System.out.println(set.pollFirst()); // removed 10
        // System.out.println(set.pollLast()); // removed 555
        // System.out.println(set.descendingSet()); // print list in desc order
        // Iterator<Integer> it = set.descendingIterator();
        // while(it.hasNext()){
        //     System.out.println(it.next());   // 400 -> 20
        // }   
        // System.out.println(set.headSet(100, true)); // include 100
        // System.out.println(set.tailSet(50, false)); // Exclude 50
        // System.out.println(set.subSet(30, true, 200, false)); // include 30 exclude 200
        
        System.out.println("Anshh");
    }
}
