import java.util.*;

public class Set_Interface {
    public static void main(String[] args) {

        Set<String> set = new HashSet<>();

        set.add("Anshh");
        set.add("Vansh");
        set.add("Rohan");

        // System.out.println(set.contains("Anshh"));
        // System.out.println(set.contains("Vansh"));
        // System.out.println(set.contains("Rohan"));

        // System.out.println(set.contains("Vivek"));

        Map<Integer, String> map = new HashMap<>();

        map.put(101, "Anshh");
        map.put(102, "Vansh");
        map.put(103, "Rohan");

        // System.out.println(map.containsKey(101));
        // System.out.println(map.get(102));
        // System.out.println(map.get(103));
        // System.out.println(map.containsKey(104));

        // System.out.println(map.put(101, "Anshh"));

        int i1 = map.get(101).hashCode();
        int i2 = Boolean.hashCode(set.contains("Anshh"));

        System.out.println(i1 == i2); // False
        System.out.println(set.equals((Object) map)); // False

        // No constructors 
        // Set<String> set1 = new HashSet<>();
        //capacity 
        // Set<String> set2 = new HashSet<>(10);
        // Capacity, Load factor
        // Set<String> set3 = new HashSet<>(10, 0.8f);
        // Collection
        // Set<Integer> set4 = new HashSet<>(List.of(1, 2, 3, 4, 5));

        // SAME FOR LINKED HASHSET
        
    }
}