// object, class, multiple, methods
import java.util.ArrayList;
import java.util.List;


class Single_Valued<T> {
    Object obj;

    void setobj(Object obj) {
        this.obj = obj;
    }

    Object getobj() {
        return obj;
    }
}

class Multi_Values<K, V> {
    K key;
    V value;

    void SetPairs(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void display() {
        System.out.println(key);
        System.out.println(value);
    }
}

public class Generic {

    public static <T> void display(T value) {
        System.out.println(value);
    }

    public static <T> T getFirst(T a, T b) {
        return a;
    }

    public static <N> N getFirstnum(N c, N d) {
        return d;
    }

    static void display(ArrayList<?> list) {

        for (Object value : list) {

            System.out.println(value);
        }
    }

    static <E> void displayE(ArrayList<E> list2) {

        for (Object value : list2) {

            System.out.println(value);
        }
    }

    public static void main(String[] args) {

        //ArrayList<Integer> numbers = new ArrayList<>();
        //ArrayList<String> names = new ArrayList<>();

        System.out.println("\nClass Generic");
        Single_Valued<Integer> b1 = new Single_Valued<>();
        b1.setobj(101);
        Integer x = (int) b1.getobj();
        System.out.println(x);

        Single_Valued<String> b2 = new Single_Valued<>();
        b2.setobj("Anshh Rohatgi ");
        String y = (String) b2.getobj();
        System.out.println(y);

        System.out.println("\nMulti value class Generic");

        Multi_Values<Integer, String> p = new Multi_Values<>();
        p.SetPairs(101, "Anshh Rohatgi ");

        p.display();

        System.err.println("\nGeneric Methods");

        display(101);
        display("Anshh");
        display(15.65);
        display('E');
        display(true);

        System.out.println(" ");
        String result = getFirst("Java", "Python");
        System.out.println(result);

        int num = getFirstnum(102, 101);
        System.out.println(num);

        System.out.println("\nWildCard : ");
        ArrayList<Integer> numbers = new ArrayList<>(List.of(10, 20, 30));
        ArrayList<String> names = new ArrayList<>(List.of("Anshh", "Rahul", "Vansh"));
        System.out.println("\nArrayList<?>");
        display(numbers);
        display(names);
        System.out.println(" ");
        System.out.println(numbers);
        System.out.println(names);
        System.out.println("\nArrayList<E> ");
        displayE(names);
        displayE(numbers);
    }
}
