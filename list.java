// import java.util.ArrayList;
// import java.util.SequencedCollection;
// import java.util.List;
// import java.util.ListIterator;
import java.util.*;
public class list{
    public static void main(String[] args) {
        
        /*SequnecedCollection || List */List<Integer> l = new ArrayList<>();
        // l.add(10);
        // l.add(20);
        // l.add(30);
        // l.add(40);
        // l.add(50);
        // l.add(60);
        // l.add(70);
        // l.add(80);        
        // l.add(90);
        // l.add(100);
        // int ten = 0;
        // while(l.getLast() <= 100){
        //     l.add(ten);
        //     ten+=10;
        // }
        for(int i=0;i<=100;i+=10){
            l.add(i);
        }
        // System.out.println(l);
    
        // System.out.println(l.getLast());
        // l.get(2);

        // System.out.println(l.indexOf(50));
        // System.out.println(l.lastIndexOf(10));

        // List<Character> l2 = List.of('a','b','c'); 
        
        // list<Character> list = new list<>();

        // list.addAll(l2);
        // System.out.println(list);

        ListIterator<Integer> it = l.listIterator(0);
        // System.out.println("hasNext || next ");
        // while(it.hasNext()){
        //     System.out.println(it.next());
        // }
        // System.out.println("hasNext || nextIndex ");
        // while(it.hasNext()){
        //     System.out.println(it.nextIndex());
        //     it.next();
        // }
        // System.out.println("hasPrevious || previous ");
        // while(it.hasPrevious()){
        //     System.out.println(it.previous());
        // }
        // System.out.println("hasprevious || previousIndex ");
        // while(it.hasPrevious()){
        //     System.out.println(it.previousIndex());
        //     it.previous();
        // }



        System.out.println("hasNext || next || nextIndex ");
        while(it.hasNext()){
            System.out.println(it.nextIndex()+" || "+ it.next());
        }
    
        System.out.println("hasPrevious || previous ");
        while(it.hasPrevious()){
            System.out.println(it.previousIndex()+" || "+ it.previous());
        }
    
    
    }
}