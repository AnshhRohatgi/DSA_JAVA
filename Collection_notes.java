
/*

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Predicate;
import java.util.stream.Stream;
public interface Collection<E> extends Iterable<E>{
    int size();
    boolean isEmpty();
    boolean contains(Object o);
    Iterator<E> iterator();
    Object[] toArray();
    <T> T[] toArray(T[] a);
    boolean add(E e);
    boolean remove(Object o);
    boolean containsAll(Collection<?> c);
    boolean addAll(Collection<? extends E> c);
    boolean removeAll(Collection<?> c);
    boolean retainAll(Collection<?> c);
    void clear();
    boolean equals(Object o);
    int hashCode();


    // Modern java methods ->
    default boolean removeIf(Predicate<? super E> filter) {
        Object.requireNonNull(filter);
        boolean removed = false;
        Iterator<E> each = iterator();
        while (each.hasNext()) {
            if (filter.test(each.next())) {
                each.remove();
                removed = true;
            }
        }
        return removed;
    }

    default Spliterator<E> spliterator() {
        return Spliterator.spliterator(this, 0);
    }

    default Stream<E> stream() {
        return StreamSupport.stream(spliterator(), false);
    }

    default Stream<E> parallelStream() {
        return StreamSupport.stream(spliterator(), true);
    }
}


*/

import java.util.*;

public class Collection_notes {
    public static void main(String[] args) {

        ArrayList<Integer> c = new ArrayList<>();
        c.add(10);
        c.add(20);
        c.add(30);
        c.add(30);
        c.add(40);

        // size()
        // int n = c.size();
        // System.out.println(n);
        // System.out.println(c.size());
        // System.out.println(c.isEmpty());
        // System.out.println(c.contains(20));
        // // Object toArray();
        // Object[] obj = c.toArray();
        // for (Object o : obj) {
        // System.out.println(o); // it gives objective array
        // }

        // T[] toArray(T[] a)
        // Integer[] arr2 = new Integer[0]; //Denotion only
        // Integer[] arr = c.toArray(arr2);
        // for (Integer i : arr) {
        // System.out.println(i);
        // }

        // boolean add(E e);

        // boolean b = c.add(40);
        // System.out.println(b); // false when dublicate value
        // boolean remove(Object obj);
        // System.out.println(c.remove(2));
        // for (Integer i : c) {
        // System.out.println(i);
        // }

        // boolean addAll(Collection<? Extends E> c);

        c.addAll(List.of(50,60,70,80));
        // System.out.println(c); // this function overrides the toString fuctions to
        // gets a array in [x,y,z] format

        // containsAll(Collection<?> c);
        // System.out.println(c.containsAll(List.of(10,20,30)));

        // boolean removeall(Collection<?> c)
        // c.removeAll(List.of(60,70,80));
        // System.out.println(c);

        // booleam retainAll(Collection<?> c) -> Interselection //this will remove all
        // elements which is not retained

        // c.retainAll(List.of(60, 70, 80));
        // System.out.println(c);

        //void clear();
        // c.clear();
        // System.out.println(c);

        
    }
}