import java.util.*;

public class iterators {
    public static void main(String[] args) {

        //ArrayList --->

        List<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(40);
        list1.add(50);

        Iterator<Integer> IT1 = list1.iterator();
        System.out.println("\nArrayList");
        while (IT1.hasNext()) {
            System.out.print(IT1.next()+" ");
        }

        //LinkedList --->

        List<Integer> list2  = new LinkedList<>();
        list2.add(10);
        list2.add(20);
        list2.add(30);
        list2.add(40);
        list2.add(50);

        Iterator<Integer> IT2 = list2.iterator();
        System.out.println("\nLinkedList");
        while (IT2.hasNext()) {
            System.out.print(IT2.next()+" -> ");
        }
        System.out.print("NULL");

        // HashSet ---> 

        HashSet<Integer> list3 = new HashSet<>();
        list3.add(10);
        list3.add(20);
        list3.add(30);
        list3.add(40);
        list3.add(50);

        Iterator<Integer> IT3 = list3.iterator();
        System.out.println("\nHashSet");
        while (IT3.hasNext()) {
            System.out.print(IT3.next()+" ");
        }
    
        // TreeSet --->

        TreeSet<Integer> list4 = new TreeSet<>();
        list4.add(10);
        list4.add(20);
        list4.add(30);
        list4.add(40);
        list4.add(50);

        Iterator<Integer> IT4 = list4.iterator();
        System.out.println("\nTreeSet");
        while (IT4.hasNext()) {
            System.out.print(IT4.next()+" ");
        }
    
        // Stack --->

        Stack<Integer> list5 = new Stack<>();
        list5.add(10);
        list5.add(20);
        list5.add(30);
        list5.add(40);
        list5.add(50);

        Iterator<Integer> IT5 = list5.iterator();
        System.out.println("\nStack");
        while (IT5.hasNext()) {
            System.out.println(IT5.next()+"");
        }

        // Queue --->

        Deque<Integer> list6 = new ArrayDeque<>();
        list6.add(10);
        list6.add(20);
        list6.add(30);
        list6.add(40);
        list6.add(50);

        Iterator<Integer> IT6 = list6.iterator();
        System.out.println("\nArrayDeque");
        while (IT6.hasNext()) {
            System.out.print(IT6.next()+"|");
        }

        // Vector --->

        List<Integer> list7 = new Vector<>();
        list7.add(10);
        list7.add(20);
        list7.add(30);
        list7.add(40);
        list7.add(50);

        Iterator<Integer> IT7 = list7.iterator();
        System.out.println("\nVector");
        while (IT7.hasNext()) {
            System.out.print(IT7.next()+" ");
        }

        // PriorityQueue --->

        java.util.Queue<Integer> list8 = new PriorityQueue<>();
        list8.add(10);
        list8.add(20);
        list8.add(30);
        list8.add(40);
        list8.add(50);

        Iterator<Integer> IT8 = list8.iterator();
        System.out.println("\nPriorityQueue");
        while (IT8.hasNext()) {
            System.out.print(IT8.next()+"|");
        }



    }
}
