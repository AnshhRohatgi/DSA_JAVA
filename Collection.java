// - ArrayList → Store multiple values.
// - LinkedList → Store values using linked nodes.
// - HashMap → Store key-value pairs.
// - HashSet → Store unique values.
// - TreeMap → Store key-value pairs in sorted key order.
// - PriorityQueue → Process elements according to priority.


// import java.util.ArrayList;
// import java.util.LinkedList;
// import java.util.HashMap;
// import java.util.TreeMap;
import java.util.PriorityQueue;

public class Collection {

    public static void main(String[] args) {
        
        // ArrayList<Integer> arr = new ArrayList<>();
        // ArrayList<Integer> arr2 = new ArrayList<>();

        // arr2.add(1000);
        // arr2.add(2000);
        // arr2.add(3000);
        
        // int n = 0;
        // while(n<=100){
        //     arr.add(n);
        //     n+=10;
        // }
        
        // System.out.println("Original : "+arr);
        
        //ADDITION ->
        // arr.addFirst(0);                                     adds 0 at 0th index
        // arr.addlast(0);                                      adds 0 at n-1th index
        // arr.add(5, 2000);                                    adds 2000 at 5th index
        // arr.addAll(arr2);                                    adds arr2 in arr from last
        // arr.addAll(9, arr2);                                 adds arr2 in arr from 9th index    


        
        // CLEAR ->
        // System.out.println("arr.clear(); : []");             []
        
        // CLONE ->
        // System.out.println("After clone : "+arr);            clones arr
        
        // CONTAINS ->
        // System.out.println(arr.contains(50));                true
        // System.err.println(arr.containsAll(arr2));           false

        // EQUALS ->
        // System.out.println(arr.equals(arr2));                false
        
        // ENSURE CAPACITY ->
        // arr.ensureCapacity(10);                              ensures arr has 10 elements
        
        // FOR EACH LOOP ->
        // arr.forEach(System.out::println);                    loop line by line

        // GET ->
        // System.err.println(arr.get(5));                      get 5th index element, 50

        // HASHCODE ->
        // System.out.println(arr.hashCode());                  -251257903
        
        // INDEX OF ->
        // System.out.println(arr.indexOf(20));                 2
        // System.out.println(arr.isEmpty());                   false
        
        // ITERATORS ->
        // System.out.println(arr.iterator());                  exception
        // System.out.println(arr.listIterator()); error
        // arr.listIterator(5); nothing

        // SYNCHRONS FUNTIONS ->
        // arr.wait();                                          Requires synchronization and handling InterruptedException.
        // arr.notify();                                        exception
        // synchronized (arr) {
        //     arr.notify();                                    nothing
        // }
        // arr.parallelStream();                                nothing
        
        // REMOVE ->
        // arr.removeFirst();                                   remove 0
        // arr.removeLast();                                    remove 100
        // arr.remove(arr);                                     removes nothing
        // arr.remove(4);                                       removes 4th index, 40
        // arr.removeAll(arr);                                  removes all
        // arr.removeIf(value -> value == 50);                  removes 50
        // System.out.println("After deletetion : "+arr);
        

        // REPLACE ->
        // arr.replaceAll(value -> 100);
        // System.out.println("After replace : "+arr);          all elements is 100

        // REVERSE ->
        // System.out.println(arr.reversed());                  resevsed list 
        
        
        // LINKEDLIST ->
        
        // LinkedList<Character> l1 = new LinkedList<>();
        // LinkedList<Character> l2 = new LinkedList<>();
        

        //Add ->
        // l2.add('A');
        // l2.add('B');
        // l2.add('C');
        // l2.add('D');
        // l2.add('1');
        // l2.add('2');
        // l2.add('3');
        // l2.add('4');
        // l2.add('A');
        // l2.add('B');
        // l2.add('C');
        // l2.add('D');

        // for(char i='a';i<='z';i++){
        //     l1.add(i);
        // }
        
        // l1.addLast('a'); 
        // l1.addFirst('z');

        // l2.add(0, 'a');                                      add a in 0th index
        // l2.addAll(l1);                   l2+l1
        // l2.addAll(3, l1);                adds l1 from 3rd index
        // l1.addAll(l2);

        //remove ->

        // l1.remove();                     first element is removed
        // l1.remove(1);                    removes b
        // l1.removeAll(l2);                removes ABCD
        // l1.removeFirstOccurrence('a');
        // l1.removeLastOccurrence('z');
        
        // l2.removeFirstOccurrence('A');
        // l2.removeLastOccurrence('D');

        // l1.removeIf(value -> value == 'a');

        /*
        List 1 : [a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y]
        List 2 : [B, C, D, A, B, C, D, A, B, C] 
        */

        // l2.clear();
        // l2.clone();
        // System.out.println(l1.contains('z'));
        // l2.descendingIterator();         nothing 

        // char A1[] = new char[l1.toArray()];  INVALID

        
        // System.out.println("List 1 : "+l1);
        // System.out.println("List 2 : "+l2);
            

        //HASHMAP
        
        // HashMap<Integer, String> h1 = new HashMap<>();

        // h1.put(101, "Anshh");
        // h1.put(102, "vansh");
        // h1.put(103, "Sam");
        // h1.put(104, "Pooja");
        // h1.put(105, "Om");

        // System.out.println(h1);

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        // for(int i=0;i<=100;i=+10){
        //     pq.add(i);
        // }
        pq.add(10);
        pq.add(20);
        pq.add(30);
        pq.add(40);
        pq.add(50);
        pq.add(60);
        System.out.println(pq);
        
        /*
        int n =89;
        int k =3;
        
        int result = 0;
        
        for(int i=1;i<=n;i++){
            result = (result + k)%i;
        }
        System.out.println(result+1);
        */
    }
}